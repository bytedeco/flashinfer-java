package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:227 (function). */
public final class splat implements ai.flashinfer.NativeMappable {
    private final long address;
    public splat(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:227 */
    public static native void comm_moe_alltoall_sentinel_splat();
}
