package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:331 (function). */
public final class canonicalize_bf16_lanes implements ai.flashinfer.NativeMappable {
    private final long address;
    public canonicalize_bf16_lanes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:331 */
    public static native void comm_moe_alltoall_sentinel_canonicalize_bf16_lanes();
}
