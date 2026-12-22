package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:783 (function). */
public final class sum_group implements ai.flashinfer.NativeMappable {
    private final long address;
    public sum_group(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:783 */
    public static native void comm_moe_alltoall_sentinel_sum_group();
}
