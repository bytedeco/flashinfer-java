package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:570 (function). */
public final class list_sources implements ai.flashinfer.NativeMappable {
    private final long address;
    public list_sources(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:570 */
    public static native void comm_moe_alltoall_sentinel_list_sources();
}
