package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:1184 (function). */
public final class allreduce_opt_bytes2_unicast implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_opt_bytes2_unicast(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:1184 */
    public static native void comm_mixed_comm_allreduce_opt_bytes2_unicast();
}
