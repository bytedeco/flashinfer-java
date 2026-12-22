package ai.flashinfer.generated;

/** Generated from gemm/fp8_gemm_template_sm100.h:127 (class). */
public final class ConsumerStoreCallbacks implements ai.flashinfer.NativeMappable {
    private final long address;
    public ConsumerStoreCallbacks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/fp8_gemm_template_sm100.h. */
    public native long scalar();
    /** Mapped field from gemm/fp8_gemm_template_sm100.h. */
    public native long frg_scalar();
    /** gemm/fp8_gemm_template_sm100.h:129 */
    public static native void gemm_fp8_gemm_template_sm100_ConsumerStoreCallbacks();
    /** gemm/fp8_gemm_template_sm100.h:156 */
    public static native void gemm_fp8_gemm_template_sm100_ConsumerStoreCallbacks_2();
}
