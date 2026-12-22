package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:46 (function). */
public final class index implements ai.flashinfer.NativeMappable {
    private final long address;
    public index(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:46 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_prefill_common_index();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/decode.cuh:250 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_decode_index();
}
