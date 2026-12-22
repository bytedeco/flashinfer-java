package ai.flashinfer.nvcc;

import java.util.Random;
import org.bytedeco.cuda.global.cudart;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.ShortPointer;

/**
 * Benchmarks {@code flashinfer_single_decode.cu} (upstream FlashInfer single-decode kernel).
 *
 * <p>The kernel expects fp16 tensors with head_dim 128, so device buffers are allocated
 * through the CUDA runtime bound by JavaCPP and passed by address, as the JNI bridge does.
 */
public final class SingleDecodeBench {
    private SingleDecodeBench() {}

    // IEEE-754 binary16 encoding (Float.floatToFloat16 needs Java 20; this module targets 17).
    private static short floatToHalfBits(float value) {
        int bits = Float.floatToIntBits(value);
        int sign = (bits >>> 16) & 0x8000;
        int exponent = ((bits >>> 23) & 0xff) - 112;
        int mantissa = bits & 0x7fffff;
        if (exponent <= 0) {
            if (exponent < -10) return (short) sign;
            mantissa = (mantissa | 0x800000) >> (1 - exponent);
            return (short) (sign | ((mantissa + 0x1000) >> 13));
        }
        if (exponent >= 31) return (short) (sign | 0x7c00);
        return (short) (sign | (exponent << 10) | ((mantissa + 0x1000) >> 13));
    }

    private static ShortPointer deviceHalves(Random random, int elements) {
        short[] host = new short[elements];
        for (int i = 0; i < elements; i++) {
            // Small fp16 values: random in [-1, 1) using the fp16 bit layout of 0x3C00 = 1.0f.
            host[i] = floatToHalfBits(random.nextFloat() * 2f - 1f);
        }
        PointerPointer<Pointer> devPtr = new PointerPointer<>(1);
        check(cudart.cudaMalloc(devPtr, (long) elements * Short.BYTES));
        ShortPointer dev = new ShortPointer(devPtr.get(0));
        ShortPointer src = new ShortPointer(host);
        check(cudart.cudaMemcpy(dev, src, (long) elements * Short.BYTES, cudart.cudaMemcpyHostToDevice));
        return dev;
    }

    private static void check(int status) {
        if (status != cudart.cudaSuccess) {
            throw new IllegalStateException("CUDA error " + status + ": " + cudart.cudaGetErrorString(status));
        }
    }

    private static double runOnce(int kvLen, int qoHeads, int kvHeads, int headDim,
                                  int warmup, int iterations) {
        Random random = new Random(7L);
        ShortPointer q = deviceHalves(random, qoHeads * headDim);
        ShortPointer k = deviceHalves(random, kvLen * kvHeads * headDim);
        ShortPointer v = deviceHalves(random, kvLen * kvHeads * headDim);
        ShortPointer o = deviceHalves(random, qoHeads * headDim);
        try {
            for (int i = 0; i < warmup; i++) {
                FlashInferSingleDecodeKernel.singleDecodeWithKvCache(
                        q.address(), k.address(), v.address(), o.address(),
                        kvLen, qoHeads, kvHeads, headDim, 1);
            }
            check(cudart.cudaDeviceSynchronize());
            long start = System.nanoTime();
            for (int i = 0; i < iterations; i++) {
                FlashInferSingleDecodeKernel.singleDecodeWithKvCache(
                        q.address(), k.address(), v.address(), o.address(),
                        kvLen, qoHeads, kvHeads, headDim, 1);
            }
            check(cudart.cudaDeviceSynchronize());
            return (System.nanoTime() - start) / 1e6 / iterations;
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
        String header = String.format("%-8s %-8s %-8s %-8s %-12s", "kvLen", "qoHeads", "kvHeads", "headDim", "latency(ms)");
        System.out.println(header);
        System.out.println("-".repeat(header.length()));
        for (int[] shape : new int[][] {{512, 8, 8, 128}, {2048, 16, 8, 128}, {4096, 32, 8, 128}}) {
            double millis = runOnce(shape[0], shape[1], shape[2], shape[3], warmup, iterations);
            System.out.printf("%-8d %-8d %-8d %-8d %-12.4f%n", shape[0], shape[1], shape[2], shape[3], millis);
        }
    }
}
