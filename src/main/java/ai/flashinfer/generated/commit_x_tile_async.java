package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:513 (function). */
public final class commit_x_tile_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public commit_x_tile_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:513 */
    public static native void gemm_nvfp4_smooth_quantize_lora_down_sm120_commit_x_tile_async();
}
