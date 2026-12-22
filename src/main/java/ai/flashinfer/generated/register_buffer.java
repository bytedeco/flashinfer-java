package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:390 (function). */
public final class register_buffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public register_buffer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:390 */
    public static native void comm_vllm_custom_all_reduce_register_buffer();
}
