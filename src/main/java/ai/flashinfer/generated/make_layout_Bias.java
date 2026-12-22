package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:131 (function). */
public final class make_layout_Bias implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_layout_Bias(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:131 */
    public static native void gemm_tgv_gemm_make_layout_Bias();
}
