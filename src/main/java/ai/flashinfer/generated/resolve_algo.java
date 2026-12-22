package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:215 (function). */
public final class resolve_algo implements ai.flashinfer.NativeMappable {
    private final long address;
    public resolve_algo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:215 */
    public static native void gemm_bmm_fp8_resolve_algo();
}
