package ai.flashinfer.generated;

/** Generated from sampling.cuh:2025 (function). */
public final class MinPSamplingFromProb implements ai.flashinfer.NativeMappable {
    private final long address;
    public MinPSamplingFromProb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:2025 */
    public static native void sampling_MinPSamplingFromProb();
}
