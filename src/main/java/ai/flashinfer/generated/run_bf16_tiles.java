package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv41_bf16/prefill.cuh:14 (function). */
public final class run_bf16_tiles implements ai.flashinfer.NativeMappable {
    private final long address;
    public run_bf16_tiles(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/prefill.cuh:14 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_bf16_prefill_run_bf16_tiles();
}
