package ai.flashinfer.generated;

/** Generated from sampling.cuh:1892 (function). */
public final class SamplingFromLogits implements ai.flashinfer.NativeMappable {
    private final long address;
    public SamplingFromLogits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1892 */
    public static native void sampling_SamplingFromLogits();
}
