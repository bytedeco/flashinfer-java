package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:847 (function). */
public final class PrepareKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrepareKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:847 */
    public static native void attention_qsa_sparse_paged_PrepareKernel();
}
