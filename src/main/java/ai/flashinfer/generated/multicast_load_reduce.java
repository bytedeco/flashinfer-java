package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:50 (function). */
public final class multicast_load_reduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public multicast_load_reduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:50 */
    public static native void comm_mixed_comm_multicast_load_reduce();
}
