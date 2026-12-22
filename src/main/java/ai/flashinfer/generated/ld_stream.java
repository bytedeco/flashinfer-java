package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:170 (function). */
public final class ld_stream implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_stream(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:170 */
    public static native void comm_allreduce_fusion_ws2_specialized_ld_stream();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:41 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_table_kernel_ld_stream();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_kernel.cuh:47 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_kernel_ld_stream();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/r2_narrow.cuh:49 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_r2_narrow_ld_stream();
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_tuned.cuh:41 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_tuned_ld_stream();
}
