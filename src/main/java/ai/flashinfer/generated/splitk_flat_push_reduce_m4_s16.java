package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:813 (function). */
public final class splitk_flat_push_reduce_m4_s16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public splitk_flat_push_reduce_m4_s16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:813 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_splitk_flat_push_reduce_m4_s16();
}
