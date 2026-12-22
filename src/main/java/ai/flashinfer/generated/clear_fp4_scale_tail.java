package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_gelu_quantize_sm120.h:32 (function). */
public final class clear_fp4_scale_tail implements ai.flashinfer.NativeMappable {
    private final long address;
    public clear_fp4_scale_tail(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_gelu_quantize_sm120.h:32 */
    public static native void gemm_fp4_gemm_gelu_quantize_sm120_clear_fp4_scale_tail();
}
