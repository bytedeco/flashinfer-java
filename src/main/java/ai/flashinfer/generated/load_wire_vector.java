package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:409 (function). */
public final class load_wire_vector implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_wire_vector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:409 */
    public static native void comm_moe_alltoall_sentinel_load_wire_vector();
}
