package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1189 (function). */
public final class selectMlaGenerationKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public selectMlaGenerationKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1189 */
    public static native void trtllm_fmha_fmhaKernels_selectMlaGenerationKernel();
}
