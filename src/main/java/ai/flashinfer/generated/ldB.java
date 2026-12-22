package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:32 (function). */
public final class ldB implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldB(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:32 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_g5_ldB();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:36 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_xp_ldB();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_leader.cuh:23 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_leader_ldB();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/c00_half.cuh:33 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_c00_half_ldB();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/peer_kernel.cuh:32 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_peer_kernel_ldB();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/d26_kernel.cuh:32 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_d26_kernel_ldB();
}
