package ai.flashinfer.generated;

/** Generated from sampling.cuh:1946 (function). */
public final class TopKSamplingFromProb implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopKSamplingFromProb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1946 */
    public static native void sampling_TopKSamplingFromProb();
}
