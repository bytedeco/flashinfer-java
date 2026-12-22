package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:867 (function). */
public final class rearm_ids_and_advance_epoch implements ai.flashinfer.NativeMappable {
    private final long address;
    public rearm_ids_and_advance_epoch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:867 */
    public static native void comm_moe_alltoall_sentinel_rearm_ids_and_advance_epoch();
}
