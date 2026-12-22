package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:519 (function). */
public final class reject_masked_source implements ai.flashinfer.NativeMappable {
    private final long address;
    public reject_masked_source(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:519 */
    public static native void comm_moe_alltoall_sentinel_reject_masked_source();
}
