package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:506 (function). */
public final class accept_ids_vector implements ai.flashinfer.NativeMappable {
    private final long address;
    public accept_ids_vector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:506 */
    public static native void comm_moe_alltoall_sentinel_accept_ids_vector();
}
