package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:496 (function). */
public final class load_weight_vector implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_weight_vector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:496 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_load_weight_vector();
}
