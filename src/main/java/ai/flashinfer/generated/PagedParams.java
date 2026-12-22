package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:42 (class). */
public final class PagedParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public PagedParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh. */
    public native long lse_stride();
    /** Mapped field from attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh. */
    public native long lse_scale();
}
