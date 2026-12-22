package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:361 (function). */
public final class isDynamicNumTokensPerPageKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public isDynamicNumTokensPerPageKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:361 */
    public static native void trtllm_fmha_fmhaKernels_isDynamicNumTokensPerPageKernel();
}
