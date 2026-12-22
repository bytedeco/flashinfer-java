package ai.flashinfer.generated;

/** Generated from attention/variants.cuh:30 (class). */
public final class DefaultAttention implements ai.flashinfer.NativeMappable {
    private final long address;
    public DefaultAttention(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/variants.cuh. */
    public native long window_left();
    /** Mapped field from attention/variants.cuh. */
    public native long sm_scale_log2();
    /** Mapped field from attention/variants.cuh. */
    public native long soft_cap_pre_tanh_scale();
    /** Mapped field from attention/variants.cuh. */
    public native long logits();
    /** Mapped field from attention/variants.cuh. */
    public native long mask();
    /** attention/variants.cuh:42 */
    public static native void attention_variants_DefaultAttention();
}
