package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:45 (function). */
public final class multicast_wait_signal implements ai.flashinfer.NativeMappable {
    private final long address;
    public multicast_wait_signal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:45 */
    public static native void comm_mixed_comm_multicast_wait_signal();
}
