package ai.flashinfer.generated;

/** Generated from sampling.cuh:1808 (function). */
public final class phase2_nthrs implements ai.flashinfer.NativeMappable {
    private final long address;
    public phase2_nthrs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1808 */
    public static native void sampling_phase2_nthrs();
}
