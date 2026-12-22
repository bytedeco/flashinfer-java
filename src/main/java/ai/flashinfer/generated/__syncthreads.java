package ai.flashinfer.generated;

/** Generated from mhc/mhc_pre_glm/compact_small_split.cuh:731 (function). */
public final class __syncthreads implements ai.flashinfer.NativeMappable {
    private final long address;
    public __syncthreads(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mhc/mhc_pre_glm/compact_small_split.cuh:731 */
    public static native void mhc_mhc_pre_glm_compact_small_split___syncthreads();
    /** mhc/mhc_pre_glm/compact_small_split.cuh:742 */
    public static native void mhc_mhc_pre_glm_compact_small_split___syncthreads_2();
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:289 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_hmma___syncthreads();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:707 */
    public static native void megamoe_sm120_mxfp4_mega_moe___syncthreads();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1001 */
    public static native void megamoe_sm120_mxfp4_mega_moe___syncthreads_2();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:775 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_persistent___syncthreads();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem.cuh:658 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem___syncthreads();
}
