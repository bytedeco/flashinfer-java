package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:2003 (function). */
public final class reducescatter_multicast_multi implements ai.flashinfer.NativeMappable {
    private final long address;
    public reducescatter_multicast_multi(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:2003 */
    public static native void comm_mixed_comm_reducescatter_multicast_multi();
}
