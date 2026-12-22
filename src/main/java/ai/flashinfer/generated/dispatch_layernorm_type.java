package ai.flashinfer.generated;

/** Generated from norm.cuh:1114 (function). */
public final class dispatch_layernorm_type implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatch_layernorm_type(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:1114 */
    public static native void norm_dispatch_layernorm_type();
}
