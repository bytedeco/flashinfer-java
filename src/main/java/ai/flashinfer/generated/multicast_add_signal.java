package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:38 (function). */
public final class multicast_add_signal implements ai.flashinfer.NativeMappable {
    private final long address;
    public multicast_add_signal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:38 */
    public static native void comm_mixed_comm_multicast_add_signal();
}
