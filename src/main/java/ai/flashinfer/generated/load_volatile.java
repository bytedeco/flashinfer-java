package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:197 (function). */
public final class load_volatile implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_volatile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:197 */
    public static native void comm_moe_alltoall_sentinel_load_volatile();
    /** comm/mixed_comm.cuh:28 */
    public static native void comm_mixed_comm_load_volatile();
}
