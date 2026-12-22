package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:380 (function). */
public final class check_rank_data_capacity implements ai.flashinfer.NativeMappable {
    private final long address;
    public check_rank_data_capacity(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:380 */
    public static native void comm_vllm_custom_all_reduce_check_rank_data_capacity();
}
