package ai.flashinfer.generated;

/** Generated from sampling.cuh:1985 (function). */
public final class TopPSamplingFromProb implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopPSamplingFromProb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1985 */
    public static native void sampling_TopPSamplingFromProb();
}
