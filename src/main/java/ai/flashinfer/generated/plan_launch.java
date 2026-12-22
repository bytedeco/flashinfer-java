package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:760 (function). */
public final class plan_launch implements ai.flashinfer.NativeMappable {
    private final long address;
    public plan_launch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:760 */
    public static native void top_p_renorm_specialized_plan_launch();
}
