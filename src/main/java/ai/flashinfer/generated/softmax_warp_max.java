package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/online_softmax.cuh:44 (function). */
public final class softmax_warp_max implements ai.flashinfer.NativeMappable {
    private final long address;
    public softmax_warp_max(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/online_softmax.cuh:44 */
    public static native void attention_sparse_mla_sm120_compute_online_softmax_softmax_warp_max();
}
