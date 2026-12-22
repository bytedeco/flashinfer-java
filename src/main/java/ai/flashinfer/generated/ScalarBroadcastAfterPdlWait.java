package ai.flashinfer.generated;

/** Generated from gemm/fp8_gemm_template_sm100.h:74 (class). */
public final class ScalarBroadcastAfterPdlWait implements ai.flashinfer.NativeMappable {
    private final long address;
    public ScalarBroadcastAfterPdlWait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8_gemm_template_sm100.h:107 */
    public static native void gemm_fp8_gemm_template_sm100_ScalarBroadcastAfterPdlWait();
    /** gemm/fp8_gemm_template_sm100.h:111 */
    public static native void gemm_fp8_gemm_template_sm100_ScalarBroadcastAfterPdlWait_2();
}
