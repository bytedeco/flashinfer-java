package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:1939 (function). */
public final class reducescatter_unicast_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public reducescatter_unicast_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:1939 */
    public static native void comm_mixed_comm_reducescatter_unicast_single();
}
