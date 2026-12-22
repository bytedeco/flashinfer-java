package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:1101 (function). */
public final class launch_oneshot_moereduce_lamport implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_oneshot_moereduce_lamport(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:1101 */
    public static native void comm_trtllm_moe_allreduce_fusion_launch_oneshot_moereduce_lamport();
}
