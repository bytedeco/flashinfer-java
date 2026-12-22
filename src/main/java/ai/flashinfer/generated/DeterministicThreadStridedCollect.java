package ai.flashinfer.generated;

/** Generated from topk.cuh:283 (function). */
public final class DeterministicThreadStridedCollect implements ai.flashinfer.NativeMappable {
    private final long address;
    public DeterministicThreadStridedCollect(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:283 */
    public static native void topk_DeterministicThreadStridedCollect();
}
