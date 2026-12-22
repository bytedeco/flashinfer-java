package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:401 (function). */
public final class locate_wire_vector implements ai.flashinfer.NativeMappable {
    private final long address;
    public locate_wire_vector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:401 */
    public static native void comm_moe_alltoall_sentinel_locate_wire_vector();
}
