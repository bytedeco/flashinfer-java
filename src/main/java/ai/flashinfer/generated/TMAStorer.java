package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:74 (class). */
public final class TMAStorer implements ai.flashinfer.NativeMappable {
    private final long address;
    public TMAStorer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh. */
    public native long tma_desc_();
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:78 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_tma_TMAStorer();
}
