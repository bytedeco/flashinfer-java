package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:37 (class). */
public final class PrefillSection implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillSection(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh. */
    public native long block_stride();
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh. */
    public native long tile();
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh. */
    public native long length();
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh. */
    public native long page_block_size();
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh. */
    public native long extra();
}
