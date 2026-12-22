package ai.flashinfer.generated;

/** Generated from topk.cuh:3121 (function). */
public final class LaunchFinalizeTopKIndices implements ai.flashinfer.NativeMappable {
    private final long address;
    public LaunchFinalizeTopKIndices(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3121 */
    public static native void topk_LaunchFinalizeTopKIndices();
}
