package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:65 (function). */
public final class reduce_row_max_from_pairs implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce_row_max_from_pairs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:65 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_consumer_softmax_reduce_row_max_from_pairs();
}
