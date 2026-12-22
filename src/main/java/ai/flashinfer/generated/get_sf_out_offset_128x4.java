package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:425 (function). */
public final class get_sf_out_offset_128x4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_sf_out_offset_128x4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:425 */
    public static native void comm_trtllm_moe_allreduce_fusion_get_sf_out_offset_128x4();
    /** comm/trtllm_allreduce_fusion.cuh:594 */
    public static native void comm_trtllm_allreduce_fusion_get_sf_out_offset_128x4();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:271 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_get_sf_out_offset_128x4();
    /** norm/fused_dit_layernorm.cuh:238 */
    public static native void norm_fused_dit_layernorm_get_sf_out_offset_128x4();
}
