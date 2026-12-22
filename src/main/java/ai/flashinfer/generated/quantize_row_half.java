package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:150 (function). */
public final class quantize_row_half implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_row_half(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:150 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_quantize_row_half();
}
