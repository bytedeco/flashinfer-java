package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:184 (function). */
public final class pipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public pipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:184 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_fp8_splitkv_decode_pipeline();
}
