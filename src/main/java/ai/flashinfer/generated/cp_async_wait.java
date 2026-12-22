package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:2246 (function). */
public final class cp_async_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp_async_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:2246 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_cp_async_wait();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:467 */
    public static native void megamoe_sm120_mxfp4_mega_moe_cp_async_wait();
}
