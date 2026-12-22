package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:120 (function). */
public final class packed_assign_add implements ai.flashinfer.NativeMappable {
    private final long address;
    public packed_assign_add(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:120 */
    public static native void comm_vllm_custom_all_reduce_packed_assign_add();
}
