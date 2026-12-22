package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:224 (function). */
public final class w_head_sc_all implements ai.flashinfer.NativeMappable {
    private final long address;
    public w_head_sc_all(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:224 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_w_head_sc_all();
}
