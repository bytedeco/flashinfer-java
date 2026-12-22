package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:218 (function). */
public final class m_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public m_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:218 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_m_smem();
}
