package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:364 (function). */
public final class load_from implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_from(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:364 */
    public static native void norm_ln_silu_headers_load_from();
}
