package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:475 (function). */
public final class push_ids_and_weights implements ai.flashinfer.NativeMappable {
    private final long address;
    public push_ids_and_weights(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:475 */
    public static native void comm_moe_alltoall_sentinel_push_ids_and_weights();
}
