package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:298 (function). */
public final class resolved_algo_cache implements ai.flashinfer.NativeMappable {
    private final long address;
    public resolved_algo_cache(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:298 */
    public static native void gemm_bmm_fp8_resolved_algo_cache();
}
