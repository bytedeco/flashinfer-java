package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:408 (function). */
public final class register_graph_buffers implements ai.flashinfer.NativeMappable {
    private final long address;
    public register_graph_buffers(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:408 */
    public static native void comm_vllm_custom_all_reduce_register_graph_buffers();
}
