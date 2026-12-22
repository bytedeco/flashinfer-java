package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:651 (function). */
public final class quantize_after_partial_softmax implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_after_partial_softmax(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:651 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_consumer_softmax_quantize_after_partial_softmax();
}
