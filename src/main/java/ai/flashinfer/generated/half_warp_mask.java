package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:134 (function). */
public final class half_warp_mask implements ai.flashinfer.NativeMappable {
    private final long address;
    public half_warp_mask(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:134 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_half_warp_mask();
}
