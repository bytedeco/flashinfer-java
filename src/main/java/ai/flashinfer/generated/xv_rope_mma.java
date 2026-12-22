package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/xv_rope_mma.cuh:51 (function). */
public final class xv_rope_mma implements ai.flashinfer.NativeMappable {
    private final long address;
    public xv_rope_mma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/xv_rope_mma.cuh:51 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_xv_rope_mma_xv_rope_mma();
}
