package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:31 (function). */
public final class merge_vector implements ai.flashinfer.NativeMappable {
    private final long address;
    public merge_vector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:31 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_fp8_splitkv_decode_merge_vector();
}
