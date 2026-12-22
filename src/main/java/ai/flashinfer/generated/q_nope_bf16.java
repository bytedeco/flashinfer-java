package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:196 (function). */
public final class q_nope_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public q_nope_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:196 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_q_nope_bf16();
}
