package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:860 (function). */
public final class cudaOccupancyMaxActiveBlocksPerMultiprocessor implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaOccupancyMaxActiveBlocksPerMultiprocessor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:860 */
    public static native void attention_qsa_sparse_paged_cudaOccupancyMaxActiveBlocksPerMultiprocessor();
}
