package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:68 (function). */
public final class kv_rope implements ai.flashinfer.NativeMappable {
    private final long address;
    public kv_rope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:68 */
    public static native void attention_sparse_mla_sm120_kernels_dsv32_fp8_resources_kv_rope();
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:109 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_nvfp4_resources_kv_rope();
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:243 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_nvfp4_resources_kv_rope_2();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:176 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_kv_rope();
}
