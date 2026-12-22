package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:436 (function). */
public final class store_received_vector implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_received_vector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:436 */
    public static native void comm_moe_alltoall_sentinel_store_received_vector();
}
