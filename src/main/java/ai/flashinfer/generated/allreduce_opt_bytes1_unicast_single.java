package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:582 (function). */
public final class allreduce_opt_bytes1_unicast_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_opt_bytes1_unicast_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:582 */
    public static native void comm_mixed_comm_allreduce_opt_bytes1_unicast_single();
}
