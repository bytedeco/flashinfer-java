package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:812 (function). */
public final class online_softmax_chunk implements ai.flashinfer.NativeMappable {
    private final long address;
    public online_softmax_chunk(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:812 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_consumer_softmax_online_softmax_chunk();
}
