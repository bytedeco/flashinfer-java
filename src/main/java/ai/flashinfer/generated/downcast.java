package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:143 (function). */
public final class downcast implements ai.flashinfer.NativeMappable {
    private final long address;
    public downcast(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:143 */
    public static native void comm_vllm_custom_all_reduce_downcast();
}
