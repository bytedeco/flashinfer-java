package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:343 (function). */
public final class mx_scales_to_wire implements ai.flashinfer.NativeMappable {
    private final long address;
    public mx_scales_to_wire(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:343 */
    public static native void comm_moe_alltoall_sentinel_mx_scales_to_wire();
    /** comm/moe_alltoall_sentinel.cuh:429 */
    public static native void comm_moe_alltoall_sentinel_mx_scales_to_wire_2();
}
