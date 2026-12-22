package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:166 (function). */
public final class get_algo_identity implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_algo_identity(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:166 */
    public static native void gemm_bmm_fp8_get_algo_identity();
}
