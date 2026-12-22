package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:422 (function). */
public final class loadPacked implements ai.flashinfer.NativeMappable {
    private final long address;
    public loadPacked(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:422 */
    public static native void comm_trtllm_mnnvl_allreduce_loadPacked();
    /** comm/trtllm_mnnvl_allreduce.cuh:427 */
    public static native void comm_trtllm_mnnvl_allreduce_loadPacked_2();
}
