package ai.flashinfer.generated;

/** Generated from gemm/group_gemm_fp8_groupwise_sm100.cuh:31 (function). */
public final class compute_sm100_cutlass_group_gemm_args implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_sm100_cutlass_group_gemm_args(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/group_gemm_fp8_groupwise_sm100.cuh:31 */
    public static native void gemm_group_gemm_fp8_groupwise_sm100_compute_sm100_cutlass_group_gemm_args();
    /** gemm/group_gemm_mxfp4_groupwise_sm100.cuh:39 */
    public static native void gemm_group_gemm_mxfp4_groupwise_sm100_compute_sm100_cutlass_group_gemm_args();
}
