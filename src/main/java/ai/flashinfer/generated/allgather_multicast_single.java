package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:1454 (function). */
public final class allgather_multicast_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public allgather_multicast_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:1454 */
    public static native void comm_mixed_comm_allgather_multicast_single();
}
