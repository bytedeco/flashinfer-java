package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:211 (function). */
public final class store_volatile implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_volatile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:211 */
    public static native void comm_moe_alltoall_sentinel_store_volatile();
}
