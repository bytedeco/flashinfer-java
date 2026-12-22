package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:205 (function). */
public final class kv_buf implements ai.flashinfer.NativeMappable {
    private final long address;
    public kv_buf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:205 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_kv_buf();
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:333 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_kv_buf_2();
}
