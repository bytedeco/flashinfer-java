package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:465 (function). */
public final class atomicMaxFloat implements ai.flashinfer.NativeMappable {
    private final long address;
    public atomicMaxFloat(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_silu_headers.cuh:465 */
    public static native void norm_ln_silu_headers_atomicMaxFloat();
}
