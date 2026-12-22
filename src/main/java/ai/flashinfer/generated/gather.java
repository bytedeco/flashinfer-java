package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv41_bf16/prefill.cuh:114 (function). */
public final class gather implements ai.flashinfer.NativeMappable {
    private final long address;
    public gather(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/prefill.cuh:114 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_bf16_prefill_gather();
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/decode.cuh:97 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_bf16_decode_gather();
}
