package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/common/kv_cache_io.cuh:147 (function). */
public final class io_bulk_prefetch_l2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public io_bulk_prefetch_l2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:147 */
    public static native void attention_sparse_mla_sm120_common_kv_cache_io_io_bulk_prefetch_l2();
}
