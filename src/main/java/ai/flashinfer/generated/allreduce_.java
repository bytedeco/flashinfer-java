package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:845 (function). */
public final class allreduce_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:845 */
    public static native void norm_ln_silu_headers_allreduce_();
    /** norm/ln_silu_headers.cuh:857 */
    public static native void norm_ln_silu_headers_allreduce__2();
}
