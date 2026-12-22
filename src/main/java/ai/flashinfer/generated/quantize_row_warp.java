package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:97 (function). */
public final class quantize_row_warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_row_warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:97 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_quantize_row_warp();
}
