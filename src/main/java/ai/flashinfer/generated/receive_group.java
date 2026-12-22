package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:791 (function). */
public final class receive_group implements ai.flashinfer.NativeMappable {
    private final long address;
    public receive_group(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:791 */
    public static native void comm_moe_alltoall_sentinel_receive_group();
}
