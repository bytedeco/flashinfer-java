package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:157 (function). */
public final class st_flag_release implements ai.flashinfer.NativeMappable {
    private final long address;
    public st_flag_release(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:157 */
    public static native void comm_vllm_custom_all_reduce_st_flag_release();
    /** comm/trtllm_allreduce.cuh:249 */
    public static native void comm_trtllm_allreduce_st_flag_release();
}
