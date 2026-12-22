package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:816 (function). */
public final class allreduce_opt_bytes1_unicast_multi implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_opt_bytes1_unicast_multi(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:816 */
    public static native void comm_mixed_comm_allreduce_opt_bytes1_unicast_multi();
}
