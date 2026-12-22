package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/matrix_memory.cuh:144 (function). */
public final class load_b implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:144 */
    public static native void attention_sparse_mla_sm120_arch_matrix_memory_load_b();
}
