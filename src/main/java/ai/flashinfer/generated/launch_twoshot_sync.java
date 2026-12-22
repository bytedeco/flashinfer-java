package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1822 (function). */
public final class launch_twoshot_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_twoshot_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1822 */
    public static native void comm_trtllm_allreduce_fusion_launch_twoshot_sync();
}
