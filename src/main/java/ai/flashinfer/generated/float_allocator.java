package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1557 (function). */
public final class float_allocator implements ai.flashinfer.NativeMappable {
    private final long address;
    public float_allocator(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1557 */
    public static native void attention_scheduler_float_allocator();
    /** attention/scheduler.cuh:1897 */
    public static native void attention_scheduler_float_allocator_2();
    /** gemm/group_gemm_fp8_groupwise_sm120.cuh:251 */
    public static native void gemm_group_gemm_fp8_groupwise_sm120_float_allocator();
    /** gemm/group_gemm_fp8_groupwise_sm100.cuh:241 */
    public static native void gemm_group_gemm_fp8_groupwise_sm100_float_allocator();
    /** gemm/group_gemm_nvfp4_groupwise_sm120.cuh:296 */
    public static native void gemm_group_gemm_nvfp4_groupwise_sm120_float_allocator();
    /** gemm/gemm_groupwise_sm100.cuh:142 */
    public static native void gemm_gemm_groupwise_sm100_float_allocator();
    /** gemm/gemm_groupwise_sm100.cuh:286 */
    public static native void gemm_gemm_groupwise_sm100_float_allocator_2();
    /** gemm/group_gemm_mxfp4_groupwise_sm120.cuh:293 */
    public static native void gemm_group_gemm_mxfp4_groupwise_sm120_float_allocator();
    /** gemm/group_gemm_sm90.cuh:144 */
    public static native void gemm_group_gemm_sm90_float_allocator();
    /** gemm/group_gemm_mxfp4_groupwise_sm100.cuh:277 */
    public static native void gemm_group_gemm_mxfp4_groupwise_sm100_float_allocator();
}
