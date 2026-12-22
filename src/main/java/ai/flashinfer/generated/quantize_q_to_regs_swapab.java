package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/q_stage.cuh:99 (function). */
public final class quantize_q_to_regs_swapab implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_q_to_regs_swapab(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/q_stage.cuh:99 */
    public static native void attention_sparse_mla_sm120_compute_q_stage_quantize_q_to_regs_swapab();
}
