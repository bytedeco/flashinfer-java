package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:33 (function). */
public final class mma_m16n8k16_row_col implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_m16n8k16_row_col(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:33 */
    public static native void gemm_nvfp4_smooth_quantize_lora_down_sm120_mma_m16n8k16_row_col();
}
