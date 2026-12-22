package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:235 (function). */
public final class landing_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public landing_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:235 */
    public static native void comm_moe_alltoall_sentinel_landing_row();
}
