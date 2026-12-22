package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:32 (class). */
public final class StandardAttention implements ai.flashinfer.NativeMappable {
    private final long address;
    public StandardAttention(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla.cuh. */
    public native long sm_scale_log2();
    /** Mapped field from attention/mla.cuh. */
    public native long ckv_scale();
    /** Mapped field from attention/mla.cuh. */
    public native long kpe_scale();
    /** Mapped field from attention/mla.cuh. */
    public native long sm_scale_log2_2();
    /** Mapped field from attention/mla.cuh. */
    public native long scale_pv();
    /** attention/mla.cuh:38 */
    public static native void attention_mla_StandardAttention();
    /** attention/hopper/variants.cuh:86 */
    public static native void attention_hopper_variants_StandardAttention();
}
