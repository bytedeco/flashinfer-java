package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:711 (function). */
public final class launch_t implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_t(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:711 */
    public static native void top_p_renorm_specialized_launch_t();
}
