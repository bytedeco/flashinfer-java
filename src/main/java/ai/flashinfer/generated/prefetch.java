package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:58 (function). */
public final class prefetch implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:58 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_tma_prefetch();
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:80 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_tma_prefetch_2();
}
