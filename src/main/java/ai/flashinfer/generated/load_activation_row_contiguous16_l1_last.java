package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:364 (function). */
public final class load_activation_row_contiguous16_l1_last implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_activation_row_contiguous16_l1_last(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:364 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_load_activation_row_contiguous16_l1_last();
}
