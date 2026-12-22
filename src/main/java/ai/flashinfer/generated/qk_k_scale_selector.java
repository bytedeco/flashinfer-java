package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/scale_mma.cuh:46 (function). */
public final class qk_k_scale_selector implements ai.flashinfer.NativeMappable {
    private final long address;
    public qk_k_scale_selector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:46 */
    public static native void attention_sparse_mla_sm120_compute_scale_mma_qk_k_scale_selector();
}
