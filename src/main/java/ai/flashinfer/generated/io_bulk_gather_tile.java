package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/common/kv_cache_io.cuh:104 (function). */
public final class io_bulk_gather_tile implements ai.flashinfer.NativeMappable {
    private final long address;
    public io_bulk_gather_tile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:104 */
    public static native void attention_sparse_mla_sm120_common_kv_cache_io_io_bulk_gather_tile();
}
