package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:466 (function). */
public final class cvt_quant_to_fp4_get_sf_out_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public cvt_quant_to_fp4_get_sf_out_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:466 */
    public static native void comm_trtllm_moe_allreduce_fusion_cvt_quant_to_fp4_get_sf_out_offset();
    /** comm/trtllm_allreduce_fusion.cuh:635 */
    public static native void comm_trtllm_allreduce_fusion_cvt_quant_to_fp4_get_sf_out_offset();
    /** experimental/resserve/kext_utils.cuh:58 */
    public static native void experimental_resserve_kext_utils_cvt_quant_to_fp4_get_sf_out_offset();
}
