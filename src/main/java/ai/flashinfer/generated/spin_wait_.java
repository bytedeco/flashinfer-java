package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:621 (function). */
public final class spin_wait_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public spin_wait_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:621 */
    public static native void norm_ln_silu_headers_spin_wait_();
}
