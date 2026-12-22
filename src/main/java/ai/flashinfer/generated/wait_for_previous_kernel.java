package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:220 (function). */
public final class wait_for_previous_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_for_previous_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:220 */
    public static native void comm_moe_alltoall_sentinel_wait_for_previous_kernel();
}
