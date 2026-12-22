package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:1300 (function). */
public final class find_divisor implements ai.flashinfer.NativeMappable {
    private final long address;
    public find_divisor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:1300 */
    public static native void norm_ln_silu_headers_find_divisor();
}
