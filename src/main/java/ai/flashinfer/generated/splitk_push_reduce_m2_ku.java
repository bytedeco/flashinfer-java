package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:940 (function). */
public final class splitk_push_reduce_m2_ku implements ai.flashinfer.NativeMappable {
    private final long address;
    public splitk_push_reduce_m2_ku(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:940 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_splitk_push_reduce_m2_ku();
}
