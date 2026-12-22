package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:529 (function). */
public final class poll_ids_rows implements ai.flashinfer.NativeMappable {
    private final long address;
    public poll_ids_rows(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:529 */
    public static native void comm_moe_alltoall_sentinel_poll_ids_rows();
}
