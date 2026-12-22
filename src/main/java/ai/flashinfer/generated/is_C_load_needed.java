package ai.flashinfer.generated;

/** Generated from gemm/fp8_gemm_template_sm100.h:119 (function). */
public final class is_C_load_needed implements ai.flashinfer.NativeMappable {
    private final long address;
    public is_C_load_needed(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8_gemm_template_sm100.h:119 */
    public static native void gemm_fp8_gemm_template_sm100_is_C_load_needed();
}
