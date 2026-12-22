package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:674 (function). */
public final class allreduce_opt_bytes1_multicast_multi implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_opt_bytes1_multicast_multi(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:674 */
    public static native void comm_mixed_comm_allreduce_opt_bytes1_multicast_multi();
}
