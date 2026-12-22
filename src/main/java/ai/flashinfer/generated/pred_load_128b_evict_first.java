package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:245 (function). */
public final class pred_load_128b_evict_first implements ai.flashinfer.NativeMappable {
    private final long address;
    public pred_load_128b_evict_first(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:245 */
    public static native void attention_qsa_sparse_paged_pred_load_128b_evict_first();
}
