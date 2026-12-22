package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:56 (function). */
public final class q_rope implements ai.flashinfer.NativeMappable {
    private final long address;
    public q_rope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:56 */
    public static native void attention_sparse_mla_sm120_kernels_dsv32_fp8_resources_q_rope();
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:94 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_nvfp4_resources_q_rope();
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:228 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_nvfp4_resources_q_rope_2();
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:202 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_q_rope();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:153 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_q_rope();
}
