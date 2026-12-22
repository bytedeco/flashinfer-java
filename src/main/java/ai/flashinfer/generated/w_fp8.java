package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:85 (function). */
public final class w_fp8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public w_fp8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:85 */
    public static native void attention_sparse_mla_sm120_kernels_dsv32_fp8_resources_w_fp8();
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:227 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_w_fp8();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:194 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_w_fp8();
}
