package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:804 (function). */
public final class topp_renorm_launch implements ai.flashinfer.NativeMappable {
    private final long address;
    public topp_renorm_launch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:804 */
    public static native void top_p_renorm_specialized_topp_renorm_launch();
}
