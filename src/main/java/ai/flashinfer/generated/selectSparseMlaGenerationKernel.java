package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1063 (function). */
public final class selectSparseMlaGenerationKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public selectSparseMlaGenerationKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1063 */
    public static native void trtllm_fmha_fmhaKernels_selectSparseMlaGenerationKernel();
}
