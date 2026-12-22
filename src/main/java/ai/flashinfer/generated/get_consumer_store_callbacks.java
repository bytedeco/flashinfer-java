package ai.flashinfer.generated;

/** Generated from gemm/fp8_gemm_template_sm100.h:141 (function). */
public final class get_consumer_store_callbacks implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_consumer_store_callbacks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8_gemm_template_sm100.h:141 */
    public static native void gemm_fp8_gemm_template_sm100_get_consumer_store_callbacks();
}
