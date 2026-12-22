package ai.flashinfer.generated;

/** Generated from gemm/fp8_gemm_template_sm100.h:121 (function). */
public final class get_producer_load_callbacks implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_producer_load_callbacks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8_gemm_template_sm100.h:121 */
    public static native void gemm_fp8_gemm_template_sm100_get_producer_load_callbacks();
}
