package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:115 (function). */
public final class row_target implements ai.flashinfer.NativeMappable {
    private final long address;
    public row_target(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:115 */
    public static native void top_p_renorm_specialized_row_target();
}
