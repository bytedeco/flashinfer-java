package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:878 (function). */
public final class splitk_push_reduce_m2_s8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public splitk_push_reduce_m2_s8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:878 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_splitk_push_reduce_m2_s8();
}
