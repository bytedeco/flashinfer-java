package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:28 (class). */
public final class ProducerConsumerPipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public ProducerConsumerPipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh. */
    public native long pipeline_();
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:39 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_pipeline_ProducerConsumerPipeline();
}
