package ai.flashinfer.generated;

/** Generated from gemm/group_gemm_nvfp4_groupwise_sm120.cuh:34 (function). */
public final class safe_inc_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public safe_inc_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/group_gemm_nvfp4_groupwise_sm120.cuh:34 */
    public static native void gemm_group_gemm_nvfp4_groupwise_sm120_safe_inc_ptr();
    /** gemm/group_gemm_mxfp4_groupwise_sm120.cuh:34 */
    public static native void gemm_group_gemm_mxfp4_groupwise_sm120_safe_inc_ptr();
    /** gemm/group_gemm_mxfp4_groupwise_sm100.cuh:33 */
    public static native void gemm_group_gemm_mxfp4_groupwise_sm100_safe_inc_ptr();
}
