package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:42 (function). */
public final class producer_acquire implements ai.flashinfer.NativeMappable {
    private final long address;
    public producer_acquire(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:42 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_pipeline_producer_acquire();
}
