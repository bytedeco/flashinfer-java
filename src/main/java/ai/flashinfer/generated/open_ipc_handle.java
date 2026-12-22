package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:348 (function). */
public final class open_ipc_handle implements ai.flashinfer.NativeMappable {
    private final long address;
    public open_ipc_handle(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:348 */
    public static native void comm_vllm_custom_all_reduce_open_ipc_handle();
}
