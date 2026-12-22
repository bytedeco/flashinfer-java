package ai.flashinfer.generated;

/** Generated from attention/blackwell/fmha_cutlass_sm100.cuh:134 (function). */
public final class allocator implements ai.flashinfer.NativeMappable {
    private final long address;
    public allocator(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/fmha_cutlass_sm100.cuh:134 */
    public static native void attention_blackwell_fmha_cutlass_sm100_allocator();
    /** gemm/group_gemm_fp8_groupwise_sm120.cuh:166 */
    public static native void gemm_group_gemm_fp8_groupwise_sm120_allocator();
    /** gemm/group_gemm_fp8_groupwise_sm100.cuh:156 */
    public static native void gemm_group_gemm_fp8_groupwise_sm100_allocator();
    /** gemm/group_gemm_nvfp4_groupwise_sm120.cuh:205 */
    public static native void gemm_group_gemm_nvfp4_groupwise_sm120_allocator();
    /** gemm/group_gemm_mxfp4_groupwise_sm120.cuh:202 */
    public static native void gemm_group_gemm_mxfp4_groupwise_sm120_allocator();
    /** gemm/group_gemm_mxfp4_groupwise_sm100.cuh:186 */
    public static native void gemm_group_gemm_mxfp4_groupwise_sm100_allocator();
}
