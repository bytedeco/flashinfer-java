package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/cp_async.cuh:88 (function). */
public final class cp_async_bulk_prefetch_l2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp_async_bulk_prefetch_l2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:88 */
    public static native void attention_sparse_mla_sm120_arch_cp_async_cp_async_bulk_prefetch_l2();
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:175 */
    public static native void attention_sparse_mla_sm120_common_kv_cache_io_cp_async_bulk_prefetch_l2();
}
