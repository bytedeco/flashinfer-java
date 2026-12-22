package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/model/kv_cache_traits.cuh:266 (class). */
public final class CacheFormatInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public CacheFormatInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long query_dim();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long value_dim();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long bytes_per_token();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long inline_scale();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long nope_dim();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long rope_dim();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long num_scales();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long scale_bytes();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long data_bytes();
    /** Mapped field from attention/sparse_mla_sm120/model/kv_cache_traits.cuh. */
    public native long rope_offset();
}
