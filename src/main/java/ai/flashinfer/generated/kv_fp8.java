package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:65 (function). */
public final class kv_fp8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public kv_fp8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:65 */
    public static native void attention_sparse_mla_sm120_kernels_dsv32_fp8_resources_kv_fp8();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:162 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_kv_fp8();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:171 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_kv_fp8_2();
}
