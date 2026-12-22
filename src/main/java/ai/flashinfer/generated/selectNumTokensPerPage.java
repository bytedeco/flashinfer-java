package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:680 (function). */
public final class selectNumTokensPerPage implements ai.flashinfer.NativeMappable {
    private final long address;
    public selectNumTokensPerPage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:680 */
    public static native void trtllm_fmha_fmhaKernels_selectNumTokensPerPage();
}
