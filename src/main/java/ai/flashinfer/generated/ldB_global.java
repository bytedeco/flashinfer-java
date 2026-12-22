package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:42 (function). */
public final class ldB_global implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldB_global(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:42 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_g5_ldB_global();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/c00_half.cuh:43 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_c00_half_ldB_global();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/d26_kernel.cuh:42 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_d26_kernel_ldB_global();
}
