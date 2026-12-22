package ai.flashinfer.generated;

/** Generated from topk.cuh:3273 (function). */
public final class LaunchFilteredTopKUnified implements ai.flashinfer.NativeMappable {
    private final long address;
    public LaunchFilteredTopKUnified(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3273 */
    public static native void topk_LaunchFilteredTopKUnified();
}
