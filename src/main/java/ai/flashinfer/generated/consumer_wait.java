package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:62 (function). */
public final class consumer_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public consumer_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:62 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_pipeline_consumer_wait();
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:68 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_pipeline_consumer_wait_2();
}
