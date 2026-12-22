package ai.flashinfer.generated;

/** Generated from norm.cuh:1155 (function). */
public final class LayerNorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public LayerNorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:1155 */
    public static native void norm_LayerNorm();
    /** norm.cuh:1200 */
    public static native void norm_LayerNorm_2();
    /** norm.cuh:1204 */
    public static native void norm_LayerNorm_3();
}
