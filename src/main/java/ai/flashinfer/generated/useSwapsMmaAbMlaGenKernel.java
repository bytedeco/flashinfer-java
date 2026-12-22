package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1021 (function). */
public final class useSwapsMmaAbMlaGenKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public useSwapsMmaAbMlaGenKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1021 */
    public static native void trtllm_fmha_fmhaKernels_useSwapsMmaAbMlaGenKernel();
}
