package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:198 (function). */
public final class ns_reduce_data implements ai.flashinfer.NativeMappable {
    private final long address;
    public ns_reduce_data(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:198 */
    public static native void comm_mixed_comm_ns_reduce_data();
}
