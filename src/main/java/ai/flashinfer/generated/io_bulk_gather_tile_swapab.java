package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_swapab.cuh:65 (function). */
public final class io_bulk_gather_tile_swapab implements ai.flashinfer.NativeMappable {
    private final long address;
    public io_bulk_gather_tile_swapab(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_swapab.cuh:65 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_prefill_swapab_io_bulk_gather_tile_swapab();
}
