package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:50 (function). */
public final class ldA implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:50 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_g5_ldA();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:46 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_xp_ldA();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_leader.cuh:33 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_leader_ldA();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/c00_half.cuh:51 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_c00_half_ldA();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/peer_kernel.cuh:42 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_peer_kernel_ldA();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/d26_kernel.cuh:50 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_d26_kernel_ldA();
}
