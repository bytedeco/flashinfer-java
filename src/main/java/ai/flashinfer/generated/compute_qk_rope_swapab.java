package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/q_rope.cuh:104 (function). */
public final class compute_qk_rope_swapab implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_qk_rope_swapab(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:104 */
    public static native void attention_sparse_mla_sm120_compute_q_rope_compute_qk_rope_swapab();
}
