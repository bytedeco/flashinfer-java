package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:286 (function). */
public final class prmt implements ai.flashinfer.NativeMappable {
    private final long address;
    public prmt(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:286 */
    public static native void comm_allreduce_fusion_ws2_specialized_prmt();
    /** attention/qsa_sparse_paged.cuh:277 */
    public static native void attention_qsa_sparse_paged_prmt();
}
