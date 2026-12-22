package ai.flashinfer.generated;

/** Generated from topk.cuh:202 (function). */
public final class AdvanceRadixGroupBarrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public AdvanceRadixGroupBarrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:202 */
    public static native void topk_AdvanceRadixGroupBarrier();
}
