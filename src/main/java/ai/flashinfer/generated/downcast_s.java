package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:92 (function). */
public final class downcast_s implements ai.flashinfer.NativeMappable {
    private final long address;
    public downcast_s(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:92 */
    public static native void comm_vllm_custom_all_reduce_downcast_s();
    /** comm/vllm_custom_all_reduce.cuh:95 */
    public static native void comm_vllm_custom_all_reduce_downcast_s_2();
    /** comm/vllm_custom_all_reduce.cuh:111 */
    public static native void comm_vllm_custom_all_reduce_downcast_s_3();
}
