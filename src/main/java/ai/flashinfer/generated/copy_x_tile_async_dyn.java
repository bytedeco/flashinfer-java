package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:528 (function). */
public final class copy_x_tile_async_dyn implements ai.flashinfer.NativeMappable {
    private final long address;
    public copy_x_tile_async_dyn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:528 */
    public static native void gemm_nvfp4_smooth_quantize_lora_down_sm120_copy_x_tile_async_dyn();
}
