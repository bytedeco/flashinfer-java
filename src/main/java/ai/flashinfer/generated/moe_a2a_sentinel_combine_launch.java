package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:941 (function). */
public final class moe_a2a_sentinel_combine_launch implements ai.flashinfer.NativeMappable {
    private final long address;
    public moe_a2a_sentinel_combine_launch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:941 */
    public static native void comm_moe_alltoall_sentinel_moe_a2a_sentinel_combine_launch();
}
