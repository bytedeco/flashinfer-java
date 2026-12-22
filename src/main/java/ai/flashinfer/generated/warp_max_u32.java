package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:87 (function). */
public final class warp_max_u32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_max_u32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:87 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_warp_max_u32();
}
