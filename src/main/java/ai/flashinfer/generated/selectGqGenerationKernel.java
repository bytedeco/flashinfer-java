package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1398 (function). */
public final class selectGqGenerationKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public selectGqGenerationKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1398 */
    public static native void trtllm_fmha_fmhaKernels_selectGqGenerationKernel();
}
