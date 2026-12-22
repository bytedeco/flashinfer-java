package ai.flashinfer.generated;

/** Generated from topk.cuh:41 (function). */
public final class GetRadixTopKLaunchConfig implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetRadixTopKLaunchConfig(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:41 */
    public static native void topk_GetRadixTopKLaunchConfig();
}
