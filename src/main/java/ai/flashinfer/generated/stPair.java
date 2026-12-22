package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:63 (function). */
public final class stPair implements ai.flashinfer.NativeMappable {
    private final long address;
    public stPair(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:63 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_xp_stPair();
}
