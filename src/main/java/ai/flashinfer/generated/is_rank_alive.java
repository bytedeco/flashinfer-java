package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:276 (function). */
public final class is_rank_alive implements ai.flashinfer.NativeMappable {
    private final long address;
    public is_rank_alive(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:276 */
    public static native void comm_moe_alltoall_sentinel_is_rank_alive();
}
