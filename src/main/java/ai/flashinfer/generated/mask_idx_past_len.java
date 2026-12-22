package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/common/kv_cache_io.cuh:93 (function). */
public final class mask_idx_past_len implements ai.flashinfer.NativeMappable {
    private final long address;
    public mask_idx_past_len(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:93 */
    public static native void attention_sparse_mla_sm120_common_kv_cache_io_mask_idx_past_len();
}
