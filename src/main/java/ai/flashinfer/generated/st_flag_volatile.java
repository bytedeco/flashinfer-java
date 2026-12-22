package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:175 (function). */
public final class st_flag_volatile implements ai.flashinfer.NativeMappable {
    private final long address;
    public st_flag_volatile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:175 */
    public static native void comm_vllm_custom_all_reduce_st_flag_volatile();
}
