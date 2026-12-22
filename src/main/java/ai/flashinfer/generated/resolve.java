package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:270 (function). */
public final class resolve implements ai.flashinfer.NativeMappable {
    private final long address;
    public resolve(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:270 */
    public static native void gemm_bmm_fp8_resolve();
}
