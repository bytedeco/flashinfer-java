package ai.flashinfer.generated;

/** Generated from sampling.cuh:1658 (function). */
public final class GetSplitRowSamplingClusterSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetSplitRowSamplingClusterSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1658 */
    public static native void sampling_GetSplitRowSamplingClusterSize();
}
