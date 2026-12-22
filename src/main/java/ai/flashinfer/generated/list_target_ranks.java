package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:739 (function). */
public final class list_target_ranks implements ai.flashinfer.NativeMappable {
    private final long address;
    public list_target_ranks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:739 */
    public static native void comm_moe_alltoall_sentinel_list_target_ranks();
}
