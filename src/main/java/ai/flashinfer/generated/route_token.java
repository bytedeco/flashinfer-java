package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:362 (function). */
public final class route_token implements ai.flashinfer.NativeMappable {
    private final long address;
    public route_token(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:362 */
    public static native void comm_moe_alltoall_sentinel_route_token();
}
