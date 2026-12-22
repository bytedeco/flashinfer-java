package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:361 (function). */
public final class accumulate implements ai.flashinfer.NativeMappable {
    private final long address;
    public accumulate(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:361 */
    public static native void comm_trtllm_allreduce_accumulate();
    /** comm/mixed_comm.cuh:130 */
    public static native void comm_mixed_comm_accumulate();
    /** megamoe/detail/ptx.cuh:39 */
    public static native void megamoe_detail_ptx_accumulate();
}
