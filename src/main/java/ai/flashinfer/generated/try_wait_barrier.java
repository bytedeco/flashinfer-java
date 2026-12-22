package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:67 (function). */
public final class try_wait_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public try_wait_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:67 */
    public static native void gemm_tgv_gemm_try_wait_barrier();
}
