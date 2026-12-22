package ai.flashinfer.generated;

/** Generated from sampling.cuh:584 (function). */
public final class DeviceSamplingFromProb implements ai.flashinfer.NativeMappable {
    private final long address;
    public DeviceSamplingFromProb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:584 */
    public static native void sampling_DeviceSamplingFromProb();
}
