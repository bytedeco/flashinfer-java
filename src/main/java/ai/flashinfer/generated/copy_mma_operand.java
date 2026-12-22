package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:20 (function). */
public final class copy_mma_operand implements ai.flashinfer.NativeMappable {
    private final long address;
    public copy_mma_operand(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:20 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_nvfp4_mma_copy_mma_operand();
}
