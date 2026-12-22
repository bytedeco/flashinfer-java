package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_swapab.cuh:86 (function). */
public final class io_bulk_prefetch_l2_swapab implements ai.flashinfer.NativeMappable {
    private final long address;
    public io_bulk_prefetch_l2_swapab(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_swapab.cuh:86 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_prefill_swapab_io_bulk_prefetch_l2_swapab();
}
