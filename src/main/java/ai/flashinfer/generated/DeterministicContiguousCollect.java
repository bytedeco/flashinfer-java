package ai.flashinfer.generated;

/** Generated from topk.cuh:326 (function). */
public final class DeterministicContiguousCollect implements ai.flashinfer.NativeMappable {
    private final long address;
    public DeterministicContiguousCollect(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:326 */
    public static native void topk_DeterministicContiguousCollect();
}
