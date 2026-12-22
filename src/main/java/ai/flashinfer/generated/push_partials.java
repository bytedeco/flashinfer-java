package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:754 (function). */
public final class push_partials implements ai.flashinfer.NativeMappable {
    private final long address;
    public push_partials(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:754 */
    public static native void comm_moe_alltoall_sentinel_push_partials();
}
