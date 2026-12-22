import ai.flashinfer.FlashInferOps;
import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.javacpp.LongPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.pytorch.Device;
import org.bytedeco.pytorch.Tensor;
import org.bytedeco.pytorch.TensorOptions;
import org.bytedeco.pytorch.ScalarTypeOptional;
import org.bytedeco.pytorch.global.torch;

import static org.bytedeco.pytorch.global.torch.*;

/** Accuracy + latency check for the upstream C++ kernels wired into FlashInferOps. */
public final class UpstreamKernelBench {
    private static final int WARMUP = 10;
    private static final int ITERS = 50;

    public static void main(String[] args) {
        try (FlashInferOps ops = new FlashInferOps()) {
            System.out.println("cuda=" + FlashInferOps.cudaAvailable() + " version=" + FlashInferOps.version());
            benchMmBf16(ops, 512, 512, 512);
            benchMmBf16(ops, 1024, 4096, 4096);
            benchFusedQkRmsnormRope(ops, 1, 8, 2, 128);
            benchFusedQkRmsnormRope(ops, 256, 8, 2, 128);
            benchMxfp4Dequantize(ops, 2048, 2048);
            benchMxfp8Dequantize(ops, 2048, 2048);
            benchBmmFp8(ops, 8, 512, 512, 512);
            benchMmFp8(ops, 512, 2048, 2048);
            benchFusedDitGammaBeta(ops, 2, 64, 1024);
            benchFusedDitScaleShift(ops, 2, 64, 1024);
        }
    }

    private static void benchFusedQkRmsnormRope(FlashInferOps ops, int tokens, int headsQ, int headsK,
                                                int headDim) {
        TensorOptions opts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.BFloat16))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));
        Tensor qkv = torch.randn(new long[]{tokens, headsQ + 2 * headsK, headDim}, opts);
        Tensor qWeight = torch.ones(new long[]{headDim}, opts);
        Tensor kWeight = torch.ones(new long[]{headDim}, opts);
        Tensor qOut = torch.zeros(new long[]{tokens, headsQ, headDim}, opts);
        Tensor kOut = torch.zeros(new long[]{tokens, headsK, headDim}, opts);
        Tensor vOut = torch.zeros(new long[]{tokens, headsK, headDim}, opts);
        Tensor out = ops.fusedQkRmsnormRope(qkv, qWeight, kWeight, qOut, kOut, vOut);

        // Reference: RMSNorm over the full head_dim then RoPE, computed with ATen in fp32.
        Tensor qk = qkv.to(torch.ScalarType.Float);
        Tensor qPart = qk.narrow(1, 0, headsQ);
        Tensor kPart = qk.narrow(1, headsQ, headsK);
        Tensor vPart = qk.narrow(1, headsQ + headsK, headsK);
        Tensor qRef = rmsnormRope(qPart, qWeight.to(torch.ScalarType.Float), 1e-6f);
        Tensor kRef = rmsnormRope(kPart, kWeight.to(torch.ScalarType.Float), 1e-6f);
        double qErr = maxAbsDiff(qRef, out);
        double kErr = maxAbsDiff(kRef, kOut);
        double vErr = maxAbsDiff(vPart, vOut.to(torch.ScalarType.Float));
        System.out.printf("fusedQkRmsnormRope [%d tokens, %d q heads, %d kv heads, %d dim] "
                + "qErr=%.3e kErr=%.3e vErr=%.3e%n", tokens, headsQ, headsK, headDim, qErr, kErr, vErr);
    }

    private static Tensor rmsnormRope(Tensor x, Tensor weight, float eps) {
        Tensor xf = x.contiguous();
        Tensor variance = xf.pow(new org.bytedeco.pytorch.Scalar(2.0)).mean(
                new org.bytedeco.pytorch.LongArrayRefOptional(
                        new org.bytedeco.pytorch.LongArrayRef(
                                new org.bytedeco.javacpp.LongPointer(new long[]{-1}), 1)),
                true, new org.bytedeco.pytorch.ScalarTypeOptional());
        Tensor normed = xf.mul(torch.rsqrt(variance.add(new org.bytedeco.pytorch.Scalar(eps))));
        long headDim = xf.size(2);
        Tensor w = weight.view(new long[]{1, 1, headDim});
        return normed.mul(w);
    }

    private static double maxAbsDiff(Tensor a, Tensor b) {
        Tensor af = a.to(torch.ScalarType.Float).contiguous();
        Tensor bf = b.to(torch.ScalarType.Float).contiguous();
        float[] av = toArray(af);
        float[] bv = toArray(bf);
        double max = 0.0;
        for (int i = 0; i < av.length; ++i) max = Math.max(max, Math.abs(av[i] - bv[i]));
        return max;
    }

    private static void benchMmBf16(FlashInferOps ops, int m, int n, int k) {
        TensorOptions opts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.BFloat16))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));

        Tensor a = torch.randn(new long[]{m, k}, opts);
        Tensor b = torch.randn(new long[]{n, k}, opts);

        Tensor reference = a.matmul(b.t()).to(torch.ScalarType.Float);
        Tensor out = ops.mmBf16(a, b, null, null, null, null);

        Tensor refF = reference.contiguous();
        Tensor outF = out.to(torch.ScalarType.Float).contiguous();
        float[] r = toArray(refF);
        float[] o = toArray(outF);
        double maxAbs = 0.0, rel = 0.0;
        for (int i = 0; i < r.length; ++i) {
            double absErr = Math.abs(r[i] - o[i]);
            maxAbs = Math.max(maxAbs, absErr);
            rel = Math.max(rel, absErr / Math.max(1e-6, Math.abs(r[i])));
        }

        for (int i = 0; i < WARMUP; ++i) out = ops.mmBf16(a, b, null, null, null, null);
        long t0 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) out = ops.mmBf16(a, b, null, null, null, null);
        long t1 = System.nanoTime();
        for (int i = 0; i < WARMUP; ++i) a.matmul(b.t());
        long t2 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) a.matmul(b.t());
        long t3 = System.nanoTime();

        double flashInferMs = (t1 - t0) / 1e6 / ITERS;
        double atenMs = (t3 - t2) / 1e6 / ITERS;
        System.out.printf("mmBf16 [%dx%dx%d] maxAbsErr=%.4e maxRelErr=%.4e flashinfer=%.4f ms aten=%.4f ms speedup=%.2fx%n",
                m, n, k, maxAbs, rel, flashInferMs, atenMs, atenMs / flashInferMs);
    }

    private static void benchMxfp4Dequantize(FlashInferOps ops, int n, int k) {
        long groupSize = 32;
        long packedK = k / 2;
        long numGroups = k / groupSize;
        TensorOptions byteOpts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.Byte))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));
        Tensor packed = torch.randint(0, 256, new long[]{n, packedK}, byteOpts);
        Tensor scales = torch.randint(118, 130, new long[]{n, numGroups}, byteOpts);
        Tensor groupSizeTensor = torch.tensor(new long[]{groupSize},
                new TensorOptions().dtype(new ScalarTypeOptional(torch.ScalarType.Long))
                        .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor out = ops.mxfp4DequantizeHost(packed, scales, null, groupSizeTensor, null, null);
        // Reference: expand nibbles with the E2M1 table and multiply by 2^(scale-127) in fp32.
        Tensor packedCpu = packed.cpu().to(torch.ScalarType.Long);
        Tensor scalesCpu = scales.cpu().to(torch.ScalarType.Float).sub(new org.bytedeco.pytorch.Scalar(127.0)).exp2();
        long[] vals = longArray(packedCpu);
        float[] sf = toArray(scalesCpu);
        float[] ref = new float[(int) (n * k)];
        float[] lut = {0.f, 0.5f, 1.f, 1.5f, 2.f, 3.f, 4.f, 6.f, 0.f, -0.5f, -1.f, -1.5f, -2.f, -3.f, -4.f, -6.f};
        for (int i = 0; i < vals.length; ++i) {
            long row = i / packedK;
            long col = (i % packedK) * 2;
            int packedByte = (int) vals[i];
            ref[2 * i] = lut[packedByte & 0xF] * sf[(int) (row * numGroups + col / groupSize)];
            ref[2 * i + 1] = lut[(packedByte >> 4) & 0xF] * sf[(int) (row * numGroups + col / groupSize)];
        }
        double maxErr = 0;
        float[] got = toArray(out);
        for (int i = 0; i < ref.length; ++i) maxErr = Math.max(maxErr, Math.abs(ref[i] - got[i]));

        for (int i = 0; i < WARMUP; ++i) ops.mxfp4DequantizeHost(packed, scales, null, groupSizeTensor, null, null);
        long t0 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) ops.mxfp4DequantizeHost(packed, scales, null, groupSizeTensor, null, null);
        long t1 = System.nanoTime();
        double gpuMs = (t1 - t0) / 1e6 / ITERS;
        System.out.printf("mxfp4Dequantize(GPU) [%dx%d] maxAbsErr=%.3e gpu=%.4f ms%n", n, k, maxErr, gpuMs);
    }

    private static void benchMxfp8Dequantize(FlashInferOps ops, int rows, int hiddenDim) {
        TensorOptions byteOpts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.Byte))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));
        TensorOptions floatOpts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.Float))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));
        long groups = hiddenDim / 32;
        Tensor value = torch.randint(0, 127, new long[]{rows, hiddenDim}, byteOpts);
        Tensor scales = torch.randint(118, 130, new long[]{rows * groups}, byteOpts);
        Tensor out = torch.empty(new long[]{rows, hiddenDim},
                new ScalarTypeOptional(torch.ScalarType.Float),
                new org.bytedeco.pytorch.LayoutOptional(),
                new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())),
                new org.bytedeco.pytorch.BoolOptional(),
                new org.bytedeco.pytorch.MemoryFormatOptional());
        ops.mxfp8DequantizeHost(value, scales, out, null, null, null);
        // Reference: E4M3 reinterpret then multiply by 2^(scale-127), linear layout.
        Tensor valueFloat = value.view(torch.ScalarType.Float8_e4m3fn).to(torch.ScalarType.Float);
        Tensor scaleFloat = scales.to(torch.ScalarType.Float)
                .sub(new org.bytedeco.pytorch.Scalar(127.0)).exp2()
                .view(new long[]{rows, groups}).repeat_interleave(32, new org.bytedeco.pytorch.LongOptional(1),
                        new org.bytedeco.pytorch.LongOptional());
        Tensor reference = valueFloat.mul(scaleFloat);
        double maxErr = maxAbsDiff(reference, out);

        for (int i = 0; i < WARMUP; ++i) ops.mxfp8DequantizeHost(value, scales, out, null, null, null);
        long t0 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) ops.mxfp8DequantizeHost(value, scales, out, null, null, null);
        long t1 = System.nanoTime();
        double gpuMs = (t1 - t0) / 1e6 / ITERS;
        System.out.printf("mxfp8Dequantize(GPU) [%dx%d] maxAbsErr=%.3e gpu=%.4f ms%n", rows, hiddenDim, maxErr, gpuMs);
    }

    private static void benchBmmFp8(FlashInferOps ops, int batch, int m, int n, int k) {
        TensorOptions fp8Opts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.Float8_e4m3fn))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));
        TensorOptions bf16Opts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.BFloat16))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));
        Tensor a = torch.randn(new long[]{batch, m, k},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))))
                .to(torch.ScalarType.Float8_e4m3fn);
        Tensor b = torch.randn(new long[]{batch, n, k},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))))
                .to(torch.ScalarType.Float8_e4m3fn);
        Tensor d = torch.empty(new long[]{batch, m, n},
                new ScalarTypeOptional(torch.ScalarType.BFloat16),
                new org.bytedeco.pytorch.LayoutOptional(),
                new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())),
                new org.bytedeco.pytorch.BoolOptional(),
                new org.bytedeco.pytorch.MemoryFormatOptional());
        Tensor aScale = torch.tensor(new float[]{0.5f},
                new TensorOptions().dtype(new ScalarTypeOptional(torch.ScalarType.Float))
                        .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor bScale = torch.tensor(new float[]{0.25f},
                new TensorOptions().dtype(new ScalarTypeOptional(torch.ScalarType.Float))
                        .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor out = ops.bmmFp8(a, b, d, aScale, bScale, null);
        Tensor reference = torch.bmm(a.to(torch.ScalarType.Float), b.to(torch.ScalarType.Float))
                .mul(new org.bytedeco.pytorch.Scalar(0.125))
                .to(torch.ScalarType.BFloat16);
        double err = maxAbsDiff(reference, out);

        for (int i = 0; i < WARMUP; ++i) ops.bmmFp8(a, b, d, aScale, bScale, null);
        long t0 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) ops.bmmFp8(a, b, d, aScale, bScale, null);
        long t1 = System.nanoTime();
        Tensor af = a.to(torch.ScalarType.Float);
        Tensor bf = b.to(torch.ScalarType.Float);
        for (int i = 0; i < WARMUP; ++i) torch.bmm(af, bf).to(torch.ScalarType.BFloat16);
        long t2 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) torch.bmm(af, bf).to(torch.ScalarType.BFloat16);
        long t3 = System.nanoTime();
        double flashInferMs = (t1 - t0) / 1e6 / ITERS;
        double atenMs = (t3 - t2) / 1e6 / ITERS;
        System.out.printf("bmmFp8 [%dx%dx%dx%d] maxAbsErr=%.3e flashinfer=%.4f ms aten=%.4f ms speedup=%.2fx%n",
                batch, m, n, k, err, flashInferMs, atenMs, atenMs / flashInferMs);
    }

    private static void benchMmFp8(FlashInferOps ops, int m, int n, int k) {
        TensorOptions fp8Opts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.Float8_e4m3fn))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));
        TensorOptions bf16Opts = new TensorOptions()
                .dtype(new ScalarTypeOptional(torch.ScalarType.BFloat16))
                .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())));
        Tensor a = torch.randn(new long[]{m, k},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))))
                .to(torch.ScalarType.Float8_e4m3fn);
        Tensor b = torch.randn(new long[]{n, k},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))))
                .to(torch.ScalarType.Float8_e4m3fn);
        Tensor c = torch.empty(new long[]{m, n},
                new ScalarTypeOptional(torch.ScalarType.BFloat16),
                new org.bytedeco.pytorch.LayoutOptional(),
                new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA())),
                new org.bytedeco.pytorch.BoolOptional(),
                new org.bytedeco.pytorch.MemoryFormatOptional());
        Tensor out = ops.mmFp8(a, b, c, null, null, null);
        Tensor reference = torch.mm(a.to(torch.ScalarType.Float),
                b.to(torch.ScalarType.Float).t()).to(torch.ScalarType.BFloat16);
        double err = maxAbsDiff(reference, out);

        for (int i = 0; i < WARMUP; ++i) ops.mmFp8(a, b, c, null, null, null);
        long t0 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) ops.mmFp8(a, b, c, null, null, null);
        long t1 = System.nanoTime();
        Tensor af = a.to(torch.ScalarType.Float);
        Tensor bf = b.to(torch.ScalarType.Float);
        for (int i = 0; i < WARMUP; ++i) torch.mm(af, bf.t()).to(torch.ScalarType.BFloat16);
        long t2 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) torch.mm(af, bf.t()).to(torch.ScalarType.BFloat16);
        long t3 = System.nanoTime();
        double flashInferMs = (t1 - t0) / 1e6 / ITERS;
        double atenMs = (t3 - t2) / 1e6 / ITERS;
        System.out.printf("mmFp8 [%dx%dx%d] maxAbsErr=%.3e flashinfer=%.4f ms aten=%.4f ms speedup=%.2fx%n",
                m, n, k, err, flashInferMs, atenMs, atenMs / flashInferMs);
    }

    private static Tensor cudaTensor(float[] values, long[] shape, torch.ScalarType dtype) {
        Tensor cpu = torch.tensor(values, new TensorOptions()
                .dtype(new ScalarTypeOptional(dtype)));
        return cpu.reshape(shape).to(new Device(torch.kCUDA()), dtype);
    }

    private static void benchFusedDitGammaBeta(FlashInferOps ops, int batch, int rows, int hidden) {
        Tensor input = torch.randn(new long[]{batch, rows, hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor residual = torch.randn(new long[]{batch, rows, hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor gate = torch.randn(new long[]{batch, rows, hidden * 6},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))))
                .narrow(2, 0, hidden);
        Tensor gateBias = torch.zeros(new long[]{hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor gamma = torch.ones(new long[]{hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor beta = torch.zeros(new long[]{hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor residualOut = torch.zeros(new long[]{batch, rows, hidden},
                new TensorOptions().dtype(new ScalarTypeOptional(torch.ScalarType.BFloat16))
                        .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor normOut = torch.zeros(new long[]{batch, rows, hidden},
                new TensorOptions().dtype(new ScalarTypeOptional(torch.ScalarType.BFloat16))
                        .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor[] args = {input, residual, gate, gateBias, gamma, beta, null, null, null, null,
                residualOut, normOut};
        long[] ints = {0};
        double[] doubles = {1e-6};
        Tensor out = ops.fusedDitGateResidualLayernormGammaBeta(args, ints, doubles);

        // Reference: fused residual + LayerNorm + gamma/beta in fp32, done with ATen.
        Tensor x = input.to(torch.ScalarType.Float).mul(residual.to(torch.ScalarType.Float))
                .mul(gate.to(torch.ScalarType.Float).add(gateBias.to(torch.ScalarType.Float)));
        Tensor ref = torch.layer_norm(x, new long[]{hidden},
                new org.bytedeco.pytorch.TensorOptional(),
                new org.bytedeco.pytorch.TensorOptional(), 1e-6, true)
                .mul(gamma.to(torch.ScalarType.Float)).add(beta.to(torch.ScalarType.Float));
        double normErr = maxAbsDiff(ref, out);
        double residualErr = maxAbsDiff(x.to(torch.ScalarType.BFloat16), residualOut);
        double normRel = maxRelDiff(ref, out);

        for (int i = 0; i < WARMUP; ++i) ops.fusedDitGateResidualLayernormGammaBeta(args, ints, doubles);
        long t0 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) ops.fusedDitGateResidualLayernormGammaBeta(args, ints, doubles);
        long t1 = System.nanoTime();
        System.out.printf("fusedDitGateResidualLayernormGammaBeta [%dx%dx%d] normErr=%.3e normRel=%.3e residualErr=%.3e flashinfer=%.4f ms%n",
                batch, rows, hidden, normErr, normRel, residualErr, (t1 - t0) / 1e6 / ITERS);
    }

    private static void benchFusedDitScaleShift(FlashInferOps ops, int batch, int rows, int hidden) {
        Tensor input = torch.randn(new long[]{batch, rows, hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor residual = torch.randn(new long[]{batch, rows, hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor scale = torch.randn(new long[]{batch, rows, hidden * 6},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))))
                .narrow(2, 0, hidden);
        Tensor shift = torch.randn(new long[]{batch, rows, hidden * 6},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))))
                .narrow(2, 0, hidden);
        Tensor scaleBias = torch.zeros(new long[]{hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor shiftBias = torch.zeros(new long[]{hidden},
                new TensorOptions().device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor residualOut = torch.zeros(new long[]{batch, rows, hidden},
                new TensorOptions().dtype(new ScalarTypeOptional(torch.ScalarType.BFloat16))
                        .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor normOut = torch.zeros(new long[]{batch, rows, hidden},
                new TensorOptions().dtype(new ScalarTypeOptional(torch.ScalarType.BFloat16))
                        .device(new org.bytedeco.pytorch.DeviceOptional(new Device(torch.kCUDA()))));
        Tensor[] args = {input, residual, null, null, null, null, scale, scaleBias, shift, shiftBias,
                residualOut, normOut};
        long[] ints = {1};
        double[] doubles = {1e-6};
        Tensor out = ops.fusedDitResidualLayernormScaleShift(args, ints, doubles);

        Tensor x = input.to(torch.ScalarType.Float).mul(residual.to(torch.ScalarType.Float));
        Tensor ref = torch.layer_norm(x, new long[]{hidden},
                new org.bytedeco.pytorch.TensorOptional(),
                new org.bytedeco.pytorch.TensorOptional(), 1e-6, true)
                .mul(scale.to(torch.ScalarType.Float).add(scaleBias.to(torch.ScalarType.Float))
                        .add(new org.bytedeco.pytorch.Scalar(1.0)))
                .add(shift.to(torch.ScalarType.Float).add(shiftBias.to(torch.ScalarType.Float)));
        double normErr = maxAbsDiff(ref, out);
        for (int i = 0; i < WARMUP; ++i) ops.fusedDitResidualLayernormScaleShift(args, ints, doubles);
        long t0 = System.nanoTime();
        for (int i = 0; i < ITERS; ++i) ops.fusedDitResidualLayernormScaleShift(args, ints, doubles);
        long t1 = System.nanoTime();
        System.out.printf("fusedDitResidualLayernormScaleShift [%dx%dx%d] normErr=%.3e flashinfer=%.4f ms%n",
                batch, rows, hidden, normErr, (t1 - t0) / 1e6 / ITERS);
    }

    private static double maxRelDiff(Tensor a, Tensor b) {
        Tensor af = a.to(torch.ScalarType.Float).contiguous();
        Tensor bf = b.to(torch.ScalarType.Float).contiguous();
        float[] av = toArray(af);
        float[] bv = toArray(bf);
        double max = 0.0;
        for (int i = 0; i < av.length; ++i) {
            max = Math.max(max, Math.abs(av[i] - bv[i]) / Math.max(1e-6, Math.abs(av[i])));
        }
        return max;
    }

    private static long[] longArray(Tensor t) {
        Tensor cpu = t.cpu().contiguous();
        LongPointer ptr = new LongPointer(cpu.data_ptr());
        long[] values = new long[(int) cpu.numel()];
        for (int i = 0; i < values.length; ++i) values[i] = ptr.get(i);
        return values;
    }

    private static float[] toArray(Tensor t) {
        Tensor cpu = t.cpu().contiguous();
        long numel = cpu.numel();
        FloatPointer ptr = new FloatPointer(cpu.data_ptr());
        float[] values = new float[(int) numel];
        for (int i = 0; i < numel; ++i) values[i] = ptr.get(i);
        return values;
    }
}
