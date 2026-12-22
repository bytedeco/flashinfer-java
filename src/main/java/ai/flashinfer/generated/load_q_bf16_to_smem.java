package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/q_stage.cuh:59 (function). */
public final class load_q_bf16_to_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_q_bf16_to_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/q_stage.cuh:59 */
    public static native void attention_sparse_mla_sm120_compute_q_stage_load_q_bf16_to_smem();
}
