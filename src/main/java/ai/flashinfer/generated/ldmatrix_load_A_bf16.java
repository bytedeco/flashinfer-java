package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/matrix_memory.cuh:99 (function). */
public final class ldmatrix_load_A_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldmatrix_load_A_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:99 */
    public static native void attention_sparse_mla_sm120_arch_matrix_memory_ldmatrix_load_A_bf16();
}
