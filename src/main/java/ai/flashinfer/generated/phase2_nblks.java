package ai.flashinfer.generated;

/** Generated from sampling.cuh:1807 (function). */
public final class phase2_nblks implements ai.flashinfer.NativeMappable {
    private final long address;
    public phase2_nblks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1807 */
    public static native void sampling_phase2_nblks();
}
