package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:583 (function). */
public final class cvt_warp_fp16_to_fp4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public cvt_warp_fp16_to_fp4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:583 */
    public static native void comm_trtllm_moe_allreduce_fusion_cvt_warp_fp16_to_fp4();
    /** comm/trtllm_allreduce_fusion.cuh:772 */
    public static native void comm_trtllm_allreduce_fusion_cvt_warp_fp16_to_fp4();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:198 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_cvt_warp_fp16_to_fp4();
}
