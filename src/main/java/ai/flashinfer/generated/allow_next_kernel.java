package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:223 (function). */
public final class allow_next_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public allow_next_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:223 */
    public static native void comm_moe_alltoall_sentinel_allow_next_kernel();
}
