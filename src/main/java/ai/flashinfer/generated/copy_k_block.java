package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/consumer/qk_gemm.cuh:48 (function). */
public final class copy_k_block implements ai.flashinfer.NativeMappable {
    private final long address;
    public copy_k_block(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/qk_gemm.cuh:48 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_consumer_qk_gemm_copy_k_block();
}
