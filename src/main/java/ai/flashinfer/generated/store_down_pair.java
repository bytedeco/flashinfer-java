package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:500 (function). */
public final class store_down_pair implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_down_pair(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:500 */
    public static native void gemm_nvfp4_smooth_quantize_lora_down_sm120_store_down_pair();
}
