package ai.flashinfer.generated;

/** Generated from sampling.cuh:1773 (function). */
public final class phase1_nblks implements ai.flashinfer.NativeMappable {
    private final long address;
    public phase1_nblks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1773 */
    public static native void sampling_phase1_nblks();
}
