package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/model/kv_storage.cuh:39 (function). */
public final class count implements ai.flashinfer.NativeMappable {
    private final long address;
    public count(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:39 */
    public static native void attention_sparse_mla_sm120_model_kv_storage_count();
}
