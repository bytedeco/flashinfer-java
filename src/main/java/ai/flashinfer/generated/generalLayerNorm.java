package ai.flashinfer.generated;

/** Generated from norm.cuh:923 (function). */
public final class generalLayerNorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public generalLayerNorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:923 */
    public static native void norm_generalLayerNorm();
}
