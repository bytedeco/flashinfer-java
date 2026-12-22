package ai.flashinfer.generated;

/** Generated from sampling.cuh:1697 (function). */
public final class SplitRowRejectionSamplingFromProb implements ai.flashinfer.NativeMappable {
    private final long address;
    public SplitRowRejectionSamplingFromProb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1697 */
    public static native void sampling_SplitRowRejectionSamplingFromProb();
}
