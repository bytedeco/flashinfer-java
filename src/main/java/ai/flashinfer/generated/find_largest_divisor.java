package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:537 (function). */
public final class find_largest_divisor implements ai.flashinfer.NativeMappable {
    private final long address;
    public find_largest_divisor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:537 */
    public static native void norm_ln_silu_headers_find_largest_divisor();
}
