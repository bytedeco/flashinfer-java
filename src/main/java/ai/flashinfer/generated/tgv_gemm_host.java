package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:1000 (function). */
public final class tgv_gemm_host implements ai.flashinfer.NativeMappable {
    private final long address;
    public tgv_gemm_host(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:1000 */
    public static native void gemm_tgv_gemm_tgv_gemm_host();
}
