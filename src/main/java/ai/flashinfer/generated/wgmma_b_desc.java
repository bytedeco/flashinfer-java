package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:171 (function). */
public final class wgmma_b_desc implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma_b_desc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:171 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_wgmma_b_desc();
}
