package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:46 (function). */
public final class load_and_stage implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_and_stage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:46 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_v_load_and_stage();
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_k.cuh:48 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_k_load_and_stage();
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_q.cuh:46 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_q_load_and_stage();
}
