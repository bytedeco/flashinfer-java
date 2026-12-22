package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:319 (function). */
public final class prepare_online_softmax_n128 implements ai.flashinfer.NativeMappable {
    private final long address;
    public prepare_online_softmax_n128(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:319 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_consumer_softmax_prepare_online_softmax_n128();
}
