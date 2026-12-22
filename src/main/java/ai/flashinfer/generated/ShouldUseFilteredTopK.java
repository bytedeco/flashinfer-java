package ai.flashinfer.generated;

/** Generated from topk.cuh:3445 (function). */
public final class ShouldUseFilteredTopK implements ai.flashinfer.NativeMappable {
    private final long address;
    public ShouldUseFilteredTopK(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3445 */
    public static native void topk_ShouldUseFilteredTopK();
}
