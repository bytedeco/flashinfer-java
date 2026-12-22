package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:938 (function). */
public final class moe_a2a_sentinel_kernels_available implements ai.flashinfer.NativeMappable {
    private final long address;
    public moe_a2a_sentinel_kernels_available(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:938 */
    public static native void comm_moe_alltoall_sentinel_moe_a2a_sentinel_kernels_available();
}
