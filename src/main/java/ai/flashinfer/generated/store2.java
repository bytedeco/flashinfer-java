package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:63 (function). */
public final class store2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public store2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:63 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_table_kernel_store2();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_kernel.cuh:82 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_kernel_store2();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/r2_narrow.cuh:70 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_r2_narrow_store2();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_tuned.cuh:63 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_tuned_store2();
}
