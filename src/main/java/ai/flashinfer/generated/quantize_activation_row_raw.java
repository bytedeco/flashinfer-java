package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:282 (function). */
public final class quantize_activation_row_raw implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_activation_row_raw(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:282 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_quantize_activation_row_raw();
}
