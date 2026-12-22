package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_q_stage.cuh:40 (function). */
public final class load_q_values implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_q_values(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_q_stage.cuh:40 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_nvfp4_q_stage_load_q_values();
}
