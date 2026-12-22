package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:942 (function). */
public final class update_norm_stats implements ai.flashinfer.NativeMappable {
    private final long address;
    public update_norm_stats(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:942 */
    public static native void norm_ln_silu_headers_update_norm_stats();
}
