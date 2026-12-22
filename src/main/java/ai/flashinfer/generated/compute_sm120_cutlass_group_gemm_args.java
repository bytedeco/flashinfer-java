package ai.flashinfer.generated;

/** Generated from gemm/group_gemm_fp8_groupwise_sm120.cuh:40 (function). */
public final class compute_sm120_cutlass_group_gemm_args implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_sm120_cutlass_group_gemm_args(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/group_gemm_fp8_groupwise_sm120.cuh:40 */
    public static native void gemm_group_gemm_fp8_groupwise_sm120_compute_sm120_cutlass_group_gemm_args();
    /** gemm/group_gemm_mxfp4_groupwise_sm120.cuh:44 */
    public static native void gemm_group_gemm_mxfp4_groupwise_sm120_compute_sm120_cutlass_group_gemm_args();
}
