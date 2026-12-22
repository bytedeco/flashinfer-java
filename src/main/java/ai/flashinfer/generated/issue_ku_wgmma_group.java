package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:241 (function). */
public final class issue_ku_wgmma_group implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_ku_wgmma_group(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:241 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_issue_ku_wgmma_group();
}
