package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:91 (function). */
public final class upcast_s implements ai.flashinfer.NativeMappable {
    private final long address;
    public upcast_s(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:91 */
    public static native void comm_vllm_custom_all_reduce_upcast_s();
    /** comm/vllm_custom_all_reduce.cuh:110 */
    public static native void comm_vllm_custom_all_reduce_upcast_s_2();
}
