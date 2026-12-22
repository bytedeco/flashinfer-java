package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:50 (function). */
public final class ld_keep implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_keep(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:50 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_table_kernel_ld_keep();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_kernel.cuh:64 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_kernel_ld_keep();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/r2_narrow.cuh:57 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_r2_narrow_ld_keep();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_tuned.cuh:50 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_tuned_ld_keep();
}
