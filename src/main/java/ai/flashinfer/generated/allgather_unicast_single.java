package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:1517 (function). */
public final class allgather_unicast_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public allgather_unicast_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:1517 */
    public static native void comm_mixed_comm_allgather_unicast_single();
}
