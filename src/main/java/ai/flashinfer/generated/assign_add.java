package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:103 (function). */
public final class assign_add implements ai.flashinfer.NativeMappable {
    private final long address;
    public assign_add(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:103 */
    public static native void comm_vllm_custom_all_reduce_assign_add();
    /** comm/vllm_custom_all_reduce.cuh:107 */
    public static native void comm_vllm_custom_all_reduce_assign_add_2();
    /** comm/vllm_custom_all_reduce.cuh:115 */
    public static native void comm_vllm_custom_all_reduce_assign_add_3();
}
