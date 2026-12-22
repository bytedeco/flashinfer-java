package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:417 (function). */
public final class online_softmax_with_quant_fp16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public online_softmax_with_quant_fp16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:417 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_consumer_softmax_online_softmax_with_quant_fp16();
}
