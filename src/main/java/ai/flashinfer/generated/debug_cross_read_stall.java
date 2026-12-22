package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:860 (function). */
public final class debug_cross_read_stall implements ai.flashinfer.NativeMappable {
    private final long address;
    public debug_cross_read_stall(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:860 */
    public static native void comm_pcie_ipc_all_reduce_debug_cross_read_stall();
}
