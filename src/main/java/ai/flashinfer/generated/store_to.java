package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:368 (function). */
public final class store_to implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_to(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:368 */
    public static native void norm_ln_silu_headers_store_to();
}
