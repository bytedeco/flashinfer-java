package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_q_stage.cuh:70 (function). */
public final class cute_quantize_prefill_q_nvfp4_to_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public cute_quantize_prefill_q_nvfp4_to_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_q_stage.cuh:70 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_nvfp4_q_stage_cute_quantize_prefill_q_nvfp4_to_smem();
}
