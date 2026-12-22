package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:356 (function). */
public final class assign implements ai.flashinfer.NativeMappable {
    private final long address;
    public assign(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:356 */
    public static native void norm_ln_silu_headers_assign();
}
