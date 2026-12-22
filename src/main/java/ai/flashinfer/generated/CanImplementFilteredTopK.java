package ai.flashinfer.generated;

/** Generated from topk.cuh:3412 (function). */
public final class CanImplementFilteredTopK implements ai.flashinfer.NativeMappable {
    private final long address;
    public CanImplementFilteredTopK(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3412 */
    public static native void topk_CanImplementFilteredTopK();
}
