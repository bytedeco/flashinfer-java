package ai.flashinfer.generated;

/** Generated from gemm/bf16_gemm_cutlass_template.h:196 (function). */
public final class config implements ai.flashinfer.NativeMappable {
    private final long address;
    public config(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bf16_gemm_cutlass_template.h:196 */
    public static native void gemm_bf16_gemm_cutlass_template_config();
    /** gemm/fp8_gemm_cutlass_template.h:222 */
    public static native void gemm_fp8_gemm_cutlass_template_config();
}
