package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:73 (function). */
public final class stOne implements ai.flashinfer.NativeMappable {
    private final long address;
    public stOne(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:73 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_xp_stOne();
}
