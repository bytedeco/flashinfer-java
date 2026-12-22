package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:877 (function). */
public final class tgv_gemm_device implements ai.flashinfer.NativeMappable {
    private final long address;
    public tgv_gemm_device(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:877 */
    public static native void gemm_tgv_gemm_tgv_gemm_device();
}
