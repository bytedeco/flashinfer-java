package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:165 (function). */
public final class ld_flag_acquire implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_flag_acquire(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:165 */
    public static native void comm_vllm_custom_all_reduce_ld_flag_acquire();
    /** comm/trtllm_allreduce.cuh:260 */
    public static native void comm_trtllm_allreduce_ld_flag_acquire();
}
