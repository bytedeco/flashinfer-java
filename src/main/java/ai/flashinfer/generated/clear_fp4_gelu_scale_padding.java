package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_gelu_quantize_sm120.h:41 (function). */
public final class clear_fp4_gelu_scale_padding implements ai.flashinfer.NativeMappable {
    private final long address;
    public clear_fp4_gelu_scale_padding(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_gelu_quantize_sm120.h:41 */
    public static native void gemm_fp4_gemm_gelu_quantize_sm120_clear_fp4_gelu_scale_padding();
}
