package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:190 (function). */
public final class multi_gpu_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public multi_gpu_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:190 */
    public static native void comm_vllm_custom_all_reduce_multi_gpu_barrier();
    /** comm/trtllm_allreduce.cuh:283 */
    public static native void comm_trtllm_allreduce_multi_gpu_barrier();
}
