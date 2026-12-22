package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:68 (function). */
public final class prepare_tma_tensors implements ai.flashinfer.NativeMappable {
    private final long address;
    public prepare_tma_tensors(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:68 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_v_prepare_tma_tensors();
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_k.cuh:75 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_k_prepare_tma_tensors();
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_q.cuh:66 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_q_prepare_tma_tensors();
}
