package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:4060 (function). */
public final class fused_reducescatter_allreduce_opt_bytes1_multi implements ai.flashinfer.NativeMappable {
    private final long address;
    public fused_reducescatter_allreduce_opt_bytes1_multi(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:4060 */
    public static native void comm_mixed_comm_fused_reducescatter_allreduce_opt_bytes1_multi();
}
