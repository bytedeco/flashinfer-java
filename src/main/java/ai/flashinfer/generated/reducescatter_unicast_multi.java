package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:2142 (function). */
public final class reducescatter_unicast_multi implements ai.flashinfer.NativeMappable {
    private final long address;
    public reducescatter_unicast_multi(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:2142 */
    public static native void comm_mixed_comm_reducescatter_unicast_multi();
}
