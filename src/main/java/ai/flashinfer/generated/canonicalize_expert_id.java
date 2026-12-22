package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:312 (function). */
public final class canonicalize_expert_id implements ai.flashinfer.NativeMappable {
    private final long address;
    public canonicalize_expert_id(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:312 */
    public static native void comm_moe_alltoall_sentinel_canonicalize_expert_id();
}
