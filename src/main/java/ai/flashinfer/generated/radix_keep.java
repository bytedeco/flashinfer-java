package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:182 (function). */
public final class radix_keep implements ai.flashinfer.NativeMappable {
    private final long address;
    public radix_keep(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:182 */
    public static native void top_p_renorm_specialized_radix_keep();
}
