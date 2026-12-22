package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:47 (function). */
public final class gpuAssert2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public gpuAssert2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:47 */
    public static native void gemm_tgv_gemm_gpuAssert2();
}
