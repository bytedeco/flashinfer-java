package ai.flashinfer.nvcc;

import java.util.Arrays;
import java.util.Random;

/** Benchmarks the attention kernel bound straight from {@code flashinfer_bridge.cu} via nvcc. */
public final class NvccAttentionBench {
    private NvccAttentionBench() {}

    private static float[] random(Random random, int size) {
        float[] values = new float[size];
        for (int i = 0; i < size; i++) {
            values[i] = random.nextFloat() * 2f - 1f;
        }
        return values;
    }

    private static double maxError(float[] expected, float[] actual) {
        double error = 0.0;
        for (int i = 0; i < expected.length; i++) {
            error = Math.max(error, Math.abs((double) expected[i] - actual[i]));
        }
        return error;
    }

    private static RunResult run(int qLen, int kvLen, int heads, int headDim,
                                 boolean causal, int device, int warmup, int iterations) {
        Random random = new Random(42L);
        float[] q = random(random, qLen * heads * headDim);
        float[] k = random(random, kvLen * heads * headDim);
        float[] v = random(random, kvLen * heads * headDim);

        float[] reference = new float[qLen * heads * headDim];
        FlashInferBridgeKernel.attentionForward(q, k, v, reference,
                qLen, kvLen, heads, headDim, causal ? 1 : 0, -1);

        float[] out = new float[reference.length];
        for (int i = 0; i < warmup; i++) {
            FlashInferBridgeKernel.attentionForward(q, k, v, out,
                    qLen, kvLen, heads, headDim, causal ? 1 : 0, device);
        }
        FlashInferBridgeKernel.attentionResetCounters();
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            FlashInferBridgeKernel.attentionForward(q, k, v, out,
                    qLen, kvLen, heads, headDim, causal ? 1 : 0, device);
        }
        long elapsed = System.nanoTime() - start;
        double millis = elapsed / 1e6 / iterations;
        double tokensPerSecond = qLen / (elapsed / 1e9 / iterations);
        return new RunResult(qLen, kvLen, heads, headDim, causal, device,
                millis, tokensPerSecond, maxError(reference, out),
                FlashInferBridgeKernel.attentionCudaLaunches(),
                FlashInferBridgeKernel.attentionCpuFallbacks());
    }

    public static void main(String[] args) {
        int warmup = args.length > 0 ? Integer.parseInt(args[0]) : 20;
        int iterations = args.length > 1 ? Integer.parseInt(args[1]) : 200;
        System.out.println("library   = " + FlashInferBridgeKernel.version());
        System.out.println("cudaAvailable = " + FlashInferBridgeKernel.cudaAvailable());
        System.out.println("warmup=" + warmup + " iterations=" + iterations);

        int[][] shapes = {
                {64, 64, 8, 64},
                {128, 128, 8, 64},
                {128, 512, 8, 64},
                {256, 1024, 8, 128},
        };
        String header = String.format("%-6s %-6s %-6s %-7s %-7s %-6s %-12s %-14s %-12s %-9s %-9s",
                "qLen", "kvLen", "heads", "dim", "causal", "dev", "latency(ms)", "tokens/s",
                "maxError", "launches", "cpuFallbk");
        System.out.println(header);
        System.out.println("-".repeat(header.length()));
        for (int[] shape : shapes) {
            for (int device : new int[] {0, -1}) {
                RunResult r = run(shape[0], shape[1], shape[2], shape[3], true, device, warmup, iterations);
                System.out.printf("%-6d %-6d %-6d %-7d %-7s %-6d %-12.4f %-14.1f %-12.3e %-9d %-9d%n",
                        r.qLen, r.kvLen, r.heads, r.headDim, r.causal, r.device,
                        r.millis, r.tokensPerSecond, r.maxError, r.launches, r.cpuFallbacks);
            }
        }
    }

    private record RunResult(int qLen, int kvLen, int heads, int headDim, boolean causal,
                             int device, double millis, double tokensPerSecond,
                             double maxError, long launches, long cpuFallbacks) {}
}
