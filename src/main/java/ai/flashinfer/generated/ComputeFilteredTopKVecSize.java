package ai.flashinfer.generated;

/** Generated from topk.cuh:3005 (function). */
public final class ComputeFilteredTopKVecSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public ComputeFilteredTopKVecSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3005 */
    public static native void topk_ComputeFilteredTopKVecSize();
}
