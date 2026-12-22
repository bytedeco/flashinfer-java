package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:325 (function). */
public final class nvfp4_wire_xor implements ai.flashinfer.NativeMappable {
    private final long address;
    public nvfp4_wire_xor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:325 */
    public static native void comm_moe_alltoall_sentinel_nvfp4_wire_xor();
    /** comm/moe_alltoall_sentinel.cuh:422 */
    public static native void comm_moe_alltoall_sentinel_nvfp4_wire_xor_2();
}
