package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1616 (class). */
public final class IndexHelper implements ai.flashinfer.NativeMappable {
    private final long address;
    public IndexHelper(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long token_id();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long access_id_in_token();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long token_stride();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long access_id();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long access_stride();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long tot_access();
    /** comm/trtllm_allreduce_fusion.cuh:1620 */
    public static native void comm_trtllm_allreduce_fusion_IndexHelper();
}
