package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1812 (function). */
public final class get_registers_per_thread_oneshot implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_registers_per_thread_oneshot(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1812 */
    public static native void comm_trtllm_allreduce_fusion_get_registers_per_thread_oneshot();
}
