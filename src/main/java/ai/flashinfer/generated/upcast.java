package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:129 (function). */
public final class upcast implements ai.flashinfer.NativeMappable {
    private final long address;
    public upcast(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:129 */
    public static native void comm_vllm_custom_all_reduce_upcast();
    /** attention/blackwell/kernel/gather_tensor.hpp:149 */
    public static native void attention_blackwell_kernel_gather_tensor_upcast();
    /** attention/blackwell/kernel/gather_tensor.hpp:167 */
    public static native void attention_blackwell_kernel_gather_tensor_upcast_2();
}
