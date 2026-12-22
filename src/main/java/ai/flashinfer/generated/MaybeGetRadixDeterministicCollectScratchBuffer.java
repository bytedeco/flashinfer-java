package ai.flashinfer.generated;

/** Generated from topk.cuh:182 (function). */
public final class MaybeGetRadixDeterministicCollectScratchBuffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public MaybeGetRadixDeterministicCollectScratchBuffer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:182 */
    public static native void topk_MaybeGetRadixDeterministicCollectScratchBuffer();
}
