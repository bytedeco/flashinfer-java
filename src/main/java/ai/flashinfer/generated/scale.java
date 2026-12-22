package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:1496 (function). */
public final class scale implements ai.flashinfer.NativeMappable {
    private final long address;
    public scale(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:1496 */
    public static native void norm_ln_silu_headers_scale();
    /** norm/ln_silu_headers.cuh:1545 */
    public static native void norm_ln_silu_headers_scale_2();
}
