package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:197 (function). */
public final class copy_rows implements ai.flashinfer.NativeMappable {
    private final long address;
    public copy_rows(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:197 */
    public static native void attention_qsa_sparse_paged_copy_rows();
}
