package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:42 (function). */
public final class tma_store_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public tma_store_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:42 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_tma_tma_store_wait();
    /** megamoe/detail/ptx.cuh:387 */
    public static native void megamoe_detail_ptx_tma_store_wait();
}
