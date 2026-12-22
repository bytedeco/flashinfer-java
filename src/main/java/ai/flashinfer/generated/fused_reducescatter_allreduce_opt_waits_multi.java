package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:3518 (function). */
public final class fused_reducescatter_allreduce_opt_waits_multi implements ai.flashinfer.NativeMappable {
    private final long address;
    public fused_reducescatter_allreduce_opt_waits_multi(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:3518 */
    public static native void comm_mixed_comm_fused_reducescatter_allreduce_opt_waits_multi();
}
