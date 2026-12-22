package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:457 (function). */
public final class namedBarrierSync implements ai.flashinfer.NativeMappable {
    private final long address;
    public namedBarrierSync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:457 */
    public static native void norm_ln_silu_headers_namedBarrierSync();
}
