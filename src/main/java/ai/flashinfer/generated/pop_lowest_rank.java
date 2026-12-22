package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:287 (function). */
public final class pop_lowest_rank implements ai.flashinfer.NativeMappable {
    private final long address;
    public pop_lowest_rank(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:287 */
    public static native void comm_moe_alltoall_sentinel_pop_lowest_rank();
}
