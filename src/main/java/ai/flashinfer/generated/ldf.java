package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:58 (function). */
public final class ldf implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:58 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_g5_ldf();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:55 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_xp_ldf();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_leader.cuh:42 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_leader_ldf();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/c00_half.cuh:59 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_c00_half_ldf();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/peer_kernel.cuh:50 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_peer_kernel_ldf();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/d26_kernel.cuh:58 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_d26_kernel_ldf();
}
