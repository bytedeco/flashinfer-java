package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/q_rope.cuh:55 (function). */
public final class preload_q_rope_regs implements ai.flashinfer.NativeMappable {
    private final long address;
    public preload_q_rope_regs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:55 */
    public static native void attention_sparse_mla_sm120_compute_q_rope_preload_q_rope_regs();
}
