package ai.flashinfer.generated;

/** Generated from topk.cuh:453 (function). */
public final class LoadToSharedOrdered implements ai.flashinfer.NativeMappable {
    private final long address;
    public LoadToSharedOrdered(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:453 */
    public static native void topk_LoadToSharedOrdered();
}
