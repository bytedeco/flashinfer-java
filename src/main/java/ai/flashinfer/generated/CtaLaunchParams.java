package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:105 (class). */
public final class CtaLaunchParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public CtaLaunchParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/fmhaKernels.cuh. */
    public native long mMaxNumCtasQ();
    /** Mapped field from trtllm/fmha/fmhaKernels.cuh. */
    public native long mMaxNumCtasKv();
    /** Mapped field from trtllm/fmha/fmhaKernels.cuh. */
    public native long mNumCtasX();
    /** Mapped field from trtllm/fmha/fmhaKernels.cuh. */
    public native long mNumCtasY();
    /** Mapped field from trtllm/fmha/fmhaKernels.cuh. */
    public native long mNumCtasZ();
    /** Mapped field from trtllm/fmha/fmhaKernels.cuh. */
    public native long mClusterDimX();
    /** Mapped field from trtllm/fmha/fmhaKernels.cuh. */
    public native long mMultiWaveKvSplit();
}
