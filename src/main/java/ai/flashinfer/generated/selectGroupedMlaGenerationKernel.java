package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1158 (function). */
public final class selectGroupedMlaGenerationKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public selectGroupedMlaGenerationKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1158 */
    public static native void trtllm_fmha_fmhaKernels_selectGroupedMlaGenerationKernel();
}
