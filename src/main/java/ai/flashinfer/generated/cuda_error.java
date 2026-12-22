package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:17 (class). */
public final class cuda_error implements ai.flashinfer.NativeMappable {
    private final long address;
    public cuda_error(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:40 */
    public static native void comm_vllm_custom_all_reduce_cuda_error();
}
