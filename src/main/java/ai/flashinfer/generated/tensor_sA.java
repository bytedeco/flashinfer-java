package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:191 (function). */
public final class tensor_sA implements ai.flashinfer.NativeMappable {
    private final long address;
    public tensor_sA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:191 */
    public static native void gemm_tgv_gemm_tensor_sA();
}
