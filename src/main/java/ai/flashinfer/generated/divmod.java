package ai.flashinfer.generated;

/** Generated from fastdiv.cuh:32 (function). */
public final class divmod implements ai.flashinfer.NativeMappable {
    private final long address;
    public divmod(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fastdiv.cuh:32 */
    public static native void fastdiv_divmod();
    /** norm/ln_silu_headers.cuh:1358 */
    public static native void norm_ln_silu_headers_divmod();
}
