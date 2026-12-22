package ai.flashinfer.generated;

/** Generated from sampling.cuh:1774 (function). */
public final class phase1_nthrs implements ai.flashinfer.NativeMappable {
    private final long address;
    public phase1_nthrs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1774 */
    public static native void sampling_phase1_nthrs();
}
