package ai.flashinfer.generated;

/** Generated from attention/hopper/variants.cuh:103 (class). */
public final class LogitsSoftCap implements ai.flashinfer.NativeMappable {
    private final long address;
    public LogitsSoftCap(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/variants.cuh. */
    public native long pre_tanh_scale();
    /** Mapped field from attention/hopper/variants.cuh. */
    public native long post_tanh_scale();
    /** Mapped field from attention/hopper/variants.cuh. */
    public native long scale_pv();
    /** attention/hopper/variants.cuh:108 */
    public static native void attention_hopper_variants_LogitsSoftCap();
}
