package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:154 (function). */
public final class chunk_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public chunk_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:154 */
    public static native void attention_qsa_sparse_paged_chunk_offset();
}
