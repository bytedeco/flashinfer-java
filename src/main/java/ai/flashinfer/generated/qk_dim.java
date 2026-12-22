package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:141 (function). */
public final class qk_dim implements ai.flashinfer.NativeMappable {
    private final long address;
    public qk_dim(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:141 */
    public static native void attention_qsa_sparse_paged_qk_dim();
}
