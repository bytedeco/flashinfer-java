package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/model/kv_storage.cuh:43 (function). */
public final class bytes_per_token implements ai.flashinfer.NativeMappable {
    private final long address;
    public bytes_per_token(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:43 */
    public static native void attention_sparse_mla_sm120_model_kv_storage_bytes_per_token();
    /** attention/sparse_mla_sm120/model/kv_cache_traits.cuh:311 */
    public static native void attention_sparse_mla_sm120_model_kv_cache_traits_bytes_per_token();
}
