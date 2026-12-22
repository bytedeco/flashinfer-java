package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:152 (function). */
public final class hist_add implements ai.flashinfer.NativeMappable {
    private final long address;
    public hist_add(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:152 */
    public static native void top_p_renorm_specialized_hist_add();
}
