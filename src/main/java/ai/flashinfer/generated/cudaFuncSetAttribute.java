package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:851 (function). */
public final class cudaFuncSetAttribute implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaFuncSetAttribute(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:851 */
    public static native void attention_qsa_sparse_paged_cudaFuncSetAttribute();
}
