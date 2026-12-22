package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:487 (function). */
public final class allreduce_opt_bytes1_multicast_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_opt_bytes1_multicast_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:487 */
    public static native void comm_mixed_comm_allreduce_opt_bytes1_multicast_single();
}
