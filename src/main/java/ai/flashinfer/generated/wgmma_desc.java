package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:35 (function). */
public final class wgmma_desc implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma_desc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:35 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_wgmma_desc();
}
