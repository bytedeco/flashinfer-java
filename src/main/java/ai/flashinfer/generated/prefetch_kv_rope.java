package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/q_rope.cuh:67 (function). */
public final class prefetch_kv_rope implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_kv_rope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:67 */
    public static native void attention_sparse_mla_sm120_compute_q_rope_prefetch_kv_rope();
}
