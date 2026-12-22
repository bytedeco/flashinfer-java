package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:841 (function). */
public final class join_groups implements ai.flashinfer.NativeMappable {
    private final long address;
    public join_groups(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:841 */
    public static native void comm_moe_alltoall_sentinel_join_groups();
}
