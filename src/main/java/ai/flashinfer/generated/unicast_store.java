package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:80 (function). */
public final class unicast_store implements ai.flashinfer.NativeMappable {
    private final long address;
    public unicast_store(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:80 */
    public static native void comm_mixed_comm_unicast_store();
    /** comm/mixed_comm.cuh:88 */
    public static native void comm_mixed_comm_unicast_store_2();
}
