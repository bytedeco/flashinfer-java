package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:343 (function). */
public final class float2_to_lane implements ai.flashinfer.NativeMappable {
    private final long address;
    public float2_to_lane(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:343 */
    public static native void comm_pcie_ipc_all_reduce_float2_to_lane();
}
