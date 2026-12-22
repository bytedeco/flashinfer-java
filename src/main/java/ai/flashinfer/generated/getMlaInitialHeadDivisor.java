package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunner.cuh:77 (function). */
public final class getMlaInitialHeadDivisor implements ai.flashinfer.NativeMappable {
    private final long address;
    public getMlaInitialHeadDivisor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaRunner.cuh:77 */
    public static native void trtllm_fmha_fmhaRunner_getMlaInitialHeadDivisor();
    /** trtllm/fmha/fmhaKernels.cuh:397 */
    public static native void trtllm_fmha_fmhaKernels_getMlaInitialHeadDivisor();
}
