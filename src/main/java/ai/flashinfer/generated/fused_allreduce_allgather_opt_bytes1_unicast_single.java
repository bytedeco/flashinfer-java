package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:2736 (function). */
public final class fused_allreduce_allgather_opt_bytes1_unicast_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public fused_allreduce_allgather_opt_bytes1_unicast_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:2736 */
    public static native void comm_mixed_comm_fused_allreduce_allgather_opt_bytes1_unicast_single();
}
