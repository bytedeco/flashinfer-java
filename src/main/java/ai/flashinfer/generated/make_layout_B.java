package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:103 (function). */
public final class make_layout_B implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_layout_B(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:103 */
    public static native void gemm_tgv_gemm_make_layout_B();
}
