package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:1503 (function). */
public final class fp32ToE4M3 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp32ToE4M3(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:1503 */
    public static native void norm_ln_silu_headers_fp32ToE4M3();
}
