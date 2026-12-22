package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:318 (function). */
public final class canonicalize_fp4x8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public canonicalize_fp4x8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:318 */
    public static native void comm_moe_alltoall_sentinel_canonicalize_fp4x8();
}
