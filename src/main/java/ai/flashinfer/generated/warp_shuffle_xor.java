package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:423 (function). */
public final class warp_shuffle_xor implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_shuffle_xor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:423 */
    public static native void norm_ln_silu_headers_warp_shuffle_xor();
}
