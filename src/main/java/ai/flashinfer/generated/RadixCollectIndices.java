package ai.flashinfer.generated;

/** Generated from topk.cuh:753 (function). */
public final class RadixCollectIndices implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixCollectIndices(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:753 */
    public static native void topk_RadixCollectIndices();
}
