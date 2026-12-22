package ai.flashinfer.generated;

/** Generated from sampling.cuh:55 (function). */
public final class ieee_mul implements ai.flashinfer.NativeMappable {
    private final long address;
    public ieee_mul(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:55 */
    public static native void sampling_ieee_mul();
}
