package ai.flashinfer.generated;

/** Generated from topk.cuh:3425 (function). */
public final class GetTopKAlgoOverride implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetTopKAlgoOverride(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3425 */
    public static native void topk_GetTopKAlgoOverride();
}
