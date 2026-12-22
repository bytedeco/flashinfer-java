package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:863 (function). */
public final class SparsePagedAttention implements ai.flashinfer.NativeMappable {
    private final long address;
    public SparsePagedAttention(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:863 */
    public static native void attention_qsa_sparse_paged_SparsePagedAttention();
}
