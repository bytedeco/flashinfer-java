package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:455 (function). */
public final class push_vector implements ai.flashinfer.NativeMappable {
    private final long address;
    public push_vector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:455 */
    public static native void comm_moe_alltoall_sentinel_push_vector();
}
