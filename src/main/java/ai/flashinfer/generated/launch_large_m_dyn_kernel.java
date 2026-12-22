package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:906 (function). */
public final class launch_large_m_dyn_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_large_m_dyn_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:906 */
    public static native void gemm_nvfp4_smooth_quantize_lora_down_sm120_launch_large_m_dyn_kernel();
}
