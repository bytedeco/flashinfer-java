package ai.flashinfer.generated;

/** Generated from air_top_p.cuh:246 (function). */
public final class filterAndHistogram implements ai.flashinfer.NativeMappable {
    private final long address;
    public filterAndHistogram(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** air_top_p.cuh:246 */
    public static native void air_top_p_filterAndHistogram();
}
