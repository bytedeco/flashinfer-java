package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:767 (function). */
public final class launch_config implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_config(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:767 */
    public static native void top_p_renorm_specialized_launch_config();
}
