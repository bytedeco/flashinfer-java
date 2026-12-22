package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1801 (function). */
public final class launch_oneshot_lamport implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_oneshot_lamport(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1801 */
    public static native void comm_trtllm_allreduce_fusion_launch_oneshot_lamport();
}
