package ai.flashinfer.generated;

/** Generated from sampling.cuh:271 (function). */
public final class GetMaxValue implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetMaxValue(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:271 */
    public static native void sampling_GetMaxValue();
}
