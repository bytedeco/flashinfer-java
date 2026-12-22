package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:195 (function). */
public final class tensor_sB implements ai.flashinfer.NativeMappable {
    private final long address;
    public tensor_sB(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:195 */
    public static native void gemm_tgv_gemm_tensor_sB();
}
