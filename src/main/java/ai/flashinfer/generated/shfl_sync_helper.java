package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:444 (function). */
public final class shfl_sync_helper implements ai.flashinfer.NativeMappable {
    private final long address;
    public shfl_sync_helper(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:444 */
    public static native void norm_ln_silu_headers_shfl_sync_helper();
}
