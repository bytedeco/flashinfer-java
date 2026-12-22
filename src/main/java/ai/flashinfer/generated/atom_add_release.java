package ai.flashinfer.generated;

/** Generated from topk.cuh:123 (function). */
public final class atom_add_release implements ai.flashinfer.NativeMappable {
    private final long address;
    public atom_add_release(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:123 */
    public static native void topk_atom_add_release();
}
