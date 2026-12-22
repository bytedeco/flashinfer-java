package ai.flashinfer.generated;

/** Generated from air_top_p.cuh:136 (function). */
public final class calcMantissa implements ai.flashinfer.NativeMappable {
    private final long address;
    public calcMantissa(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** air_top_p.cuh:136 */
    public static native void air_top_p_calcMantissa();
}
