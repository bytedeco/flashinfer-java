package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:602 (function). */
public final class copy_pre_quant_scale_tile_async_dyn implements ai.flashinfer.NativeMappable {
    private final long address;
    public copy_pre_quant_scale_tile_async_dyn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:602 */
    public static native void gemm_nvfp4_smooth_quantize_lora_down_sm120_copy_pre_quant_scale_tile_async_dyn();
}
