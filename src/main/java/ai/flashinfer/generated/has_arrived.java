package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:229 (function). */
public final class has_arrived implements ai.flashinfer.NativeMappable {
    private final long address;
    public has_arrived(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:229 */
    public static native void comm_moe_alltoall_sentinel_has_arrived();
}
