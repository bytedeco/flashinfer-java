package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:262 (function). */
public final class red_smem_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public red_smem_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:262 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_table_kernel_red_smem_bytes();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_tuned.cuh:243 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_tuned_red_smem_bytes();
}
