package ai.flashinfer.generated;

/** Generated from sampling.cuh:60 (function). */
public final class ieee_add implements ai.flashinfer.NativeMappable {
    private final long address;
    public ieee_add(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:60 */
    public static native void sampling_ieee_add();
}
