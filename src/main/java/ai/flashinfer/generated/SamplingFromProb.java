package ai.flashinfer.generated;

/** Generated from sampling.cuh:1919 (function). */
public final class SamplingFromProb implements ai.flashinfer.NativeMappable {
    private final long address;
    public SamplingFromProb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1919 */
    public static native void sampling_SamplingFromProb();
}
