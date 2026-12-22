package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/scale_mma.cuh:81 (function). */
public final class commit_qk_acc implements ai.flashinfer.NativeMappable {
    private final long address;
    public commit_qk_acc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:81 */
    public static native void attention_sparse_mla_sm120_compute_scale_mma_commit_qk_acc();
}
