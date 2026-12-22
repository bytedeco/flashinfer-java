package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/common/kv_cache_io.cuh:70 (class). */
public final class PageGeom implements ai.flashinfer.NativeMappable {
    private final long address;
    public PageGeom(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/common/kv_cache_io.cuh. */
    public native long footer();
}
