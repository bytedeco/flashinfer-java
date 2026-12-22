package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:243 (function). */
public final class poll_until_arrived implements ai.flashinfer.NativeMappable {
    private final long address;
    public poll_until_arrived(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:243 */
    public static native void comm_moe_alltoall_sentinel_poll_until_arrived();
}
