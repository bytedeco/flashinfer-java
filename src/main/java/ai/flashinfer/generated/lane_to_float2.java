package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:328 (function). */
public final class lane_to_float2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public lane_to_float2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:328 */
    public static native void comm_pcie_ipc_all_reduce_lane_to_float2();
}
