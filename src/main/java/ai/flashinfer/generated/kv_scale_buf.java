package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:208 (function). */
public final class kv_scale_buf implements ai.flashinfer.NativeMappable {
    private final long address;
    public kv_scale_buf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:208 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_kv_scale_buf();
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:337 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_kv_scale_buf_2();
}
