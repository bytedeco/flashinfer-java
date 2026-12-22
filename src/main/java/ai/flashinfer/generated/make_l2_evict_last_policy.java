package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:341 (function). */
public final class make_l2_evict_last_policy implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_l2_evict_last_policy(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:341 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_make_l2_evict_last_policy();
}
