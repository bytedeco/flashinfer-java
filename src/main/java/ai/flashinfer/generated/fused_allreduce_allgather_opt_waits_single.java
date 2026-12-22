package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:2298 (function). */
public final class fused_allreduce_allgather_opt_waits_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public fused_allreduce_allgather_opt_waits_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:2298 */
    public static native void comm_mixed_comm_fused_allreduce_allgather_opt_waits_single();
}
