package ai.flashinfer.generated;

/** Generated from sampling.cuh:2055 (function). */
public final class TopKTopPSamplingFromProb implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopKTopPSamplingFromProb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:2055 */
    public static native void sampling_TopKTopPSamplingFromProb();
}
