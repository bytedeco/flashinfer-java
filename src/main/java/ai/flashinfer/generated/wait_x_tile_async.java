package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:517 (function). */
public final class wait_x_tile_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_x_tile_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:517 */
    public static native void gemm_nvfp4_smooth_quantize_lora_down_sm120_wait_x_tile_async();
}
