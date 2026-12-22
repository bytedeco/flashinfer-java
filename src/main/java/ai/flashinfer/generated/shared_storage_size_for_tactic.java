package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_template_sm120.h:663 (function). */
public final class shared_storage_size_for_tactic implements ai.flashinfer.NativeMappable {
    private final long address;
    public shared_storage_size_for_tactic(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:663 */
    public static native void gemm_nvfp4_svdquant_gemm_template_sm120_shared_storage_size_for_tactic();
}
