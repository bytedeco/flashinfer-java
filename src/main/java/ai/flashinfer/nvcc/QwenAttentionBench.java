package ai.flashinfer.nvcc;

import java.util.Random;
import org.bytedeco.cuda.global.cudart;
import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;

/**
 * Benchmarks {@code qwen/flashinfer_attention.cu} on real device memory.
 *
 * <p>The JavaCPP PyTorch artifact in this environment is a CPU-only build, so device
 * buffers are allocated with the CUDA runtime bound through JavaCPP instead, and the
 * kernel receives their addresses exactly like the JNI bridge does.
 */
public final class QwenAttentionBench {
    private QwenAttentionBench() {}

    private static FloatPointer deviceFloats(float[] host) {
        PointerPointer<Pointer> devPtr = new PointerPointer<>(1);
        check(cudart.cudaMalloc(devPtr, (long) host.length * Float.BYTES));
        FloatPointer dev = new FloatPointer(devPtr.get(0));
        FloatPointer src = new FloatPointer(host);
        check(cudart.cudaMemcpy(dev, src, (long) host.length * Float.BYTES,
                cudart.cudaMemcpyHostToDevice));
        return dev;
    }

    private static float[] random(Random random, int size) {
        float[] values = new float[size];
        for (int i = 0; i < size; i++) {
            values[i] = random.nextFloat() * 2f - 1f;
        }
        return values;
    }

    private static void check(int status) {
        if (status != cudart.cudaSuccess) {
            throw new IllegalStateException("CUDA error " + status + ": " + cudart.cudaGetErrorString(status));
        }
    }

    private record Result(int qLen, int kvLen, int heads, int dim, int scalarType,
                          double millis, double tokensPerSecond) {}

    private static Result runOnce(int qLen, int kvLen, int heads, int dim, int scalarType,
                                  int warmup, int iterations) {
        Random random = new Random(42L);
        FloatPointer q = deviceFloats(random(random, qLen * heads * dim));
        FloatPointer k = deviceFloats(random(random, kvLen * heads * dim));
        FloatPointer v = deviceFloats(random(random, kvLen * heads * dim));
        FloatPointer o = deviceFloats(new float[qLen * heads * dim]);
        try {
            for (int i = 0; i < warmup; i++) {
                QwenAttentionKernel.launchAttention(q.address(), k.address(), v.address(),
                        o.address(), qLen, kvLen, heads, dim, scalarType);
            }
            check(cudart.cudaDeviceSynchronize());
            long start = System.nanoTime();
            for (int i = 0; i < iterations; i++) {
                QwenAttentionKernel.launchAttention(q.address(), k.address(), v.address(),
                        o.address(), qLen, kvLen, heads, dim, scalarType);
            }
            check(cudart.cudaDeviceSynchronize());
            long elapsed = System.nanoTime() - start;
            double millis = elapsed / 1e6 / iterations;
            return new Result(qLen, kvLen, heads, dim, scalarType, millis, qLen / (millis / 1000.0));
        } finally {
            cudart.cudaFree(q);
            cudart.cudaFree(k);
            cudart.cudaFree(v);
            cudart.cudaFree(o);
        }
    }

    public static void main(String[] args) {
        int warmup = args.length > 0 ? Integer.parseInt(args[0]) : 20;
        int iterations = args.length > 1 ? Integer.parseInt(args[1]) : 100;
        String header = String.format("%-6s %-6s %-6s %-6s %-7s %-12s %-14s",
                "qLen", "kvLen", "heads", "dim", "dtype", "latency(ms)", "tokens/s");
        System.out.println(header);
        System.out.println("-".repeat(header.length()));
        // ATen ScalarType values: 6 = float, 15 = bfloat16.
        for (int scalarType : new int[] {6, 15}) {
            for (int[] shape : new int[][] {{64, 64, 8, 64}, {128, 512, 8, 64}, {256, 1024, 8, 128}}) {
                Result r = runOnce(shape[0], shape[1], shape[2], shape[3], scalarType, warmup, iterations);
                System.out.printf("%-6d %-6d %-6d %-6d %-7s %-12.4f %-14.1f%n",
                        r.qLen, r.kvLen, r.heads, r.dim,
                        r.scalarType == 15 ? "bf16" : "fp32",
                        r.millis, r.tokensPerSecond);
            }
        }
    }
}
