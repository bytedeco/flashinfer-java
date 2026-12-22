package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:755 (function). */
public final class exp2_sum_and_quantize implements ai.flashinfer.NativeMappable {
    private final long address;
    public exp2_sum_and_quantize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:755 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_consumer_softmax_exp2_sum_and_quantize();
}
