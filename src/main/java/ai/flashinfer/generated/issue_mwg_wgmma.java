package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:202 (function). */
public final class issue_mwg_wgmma implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_mwg_wgmma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:202 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_issue_mwg_wgmma();
}
