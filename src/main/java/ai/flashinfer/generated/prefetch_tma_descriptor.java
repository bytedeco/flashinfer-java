package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:47 (function). */
public final class prefetch_tma_descriptor implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_tma_descriptor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:47 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_tma_prefetch_tma_descriptor();
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:50 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_epilogue_output_writer_prefetch_tma_descriptor();
}
