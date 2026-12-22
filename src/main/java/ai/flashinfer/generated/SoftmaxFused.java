package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:46 (class). */
public final class SoftmaxFused implements ai.flashinfer.NativeMappable {
    private final long address;
    public SoftmaxFused(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh. */
    public native long row_sum();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh. */
    public native long row_max();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh. */
    public native long scores_scale();
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:63 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_consumer_softmax_SoftmaxFused();
}
