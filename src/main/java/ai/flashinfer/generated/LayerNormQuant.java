package ai.flashinfer.generated;

/** Generated from norm.cuh:1209 (function). */
public final class LayerNormQuant implements ai.flashinfer.NativeMappable {
    private final long address;
    public LayerNormQuant(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:1209 */
    public static native void norm_LayerNormQuant();
}
