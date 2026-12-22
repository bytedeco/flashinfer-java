package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/matrix_memory.cuh:68 (function). */
public final class ldmatrix_load_a_packed_16x32_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldmatrix_load_a_packed_16x32_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:68 */
    public static native void attention_sparse_mla_sm120_arch_matrix_memory_ldmatrix_load_a_packed_16x32_bytes();
}
