package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1049 (function). */
public final class getPaddedMlaTileSizeQ implements ai.flashinfer.NativeMappable {
    private final long address;
    public getPaddedMlaTileSizeQ(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1049 */
    public static native void trtllm_fmha_fmhaKernels_getPaddedMlaTileSizeQ();
}
