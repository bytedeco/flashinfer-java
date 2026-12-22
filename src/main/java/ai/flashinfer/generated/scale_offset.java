package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/model/kv_storage.cuh:63 (function). */
public final class scale_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public scale_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:63 */
    public static native void attention_sparse_mla_sm120_model_kv_storage_scale_offset();
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:93 */
    public static native void attention_sparse_mla_sm120_model_kv_storage_scale_offset_2();
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/resources.cuh:62 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_bf16_resources_scale_offset();
}
