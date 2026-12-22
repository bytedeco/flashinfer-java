package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:70 (function). */
public final class multicast_store implements ai.flashinfer.NativeMappable {
    private final long address;
    public multicast_store(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:70 */
    public static native void comm_mixed_comm_multicast_store();
}
