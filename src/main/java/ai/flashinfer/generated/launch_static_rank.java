package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:560 (function). */
public final class launch_static_rank implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_static_rank(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:560 */
    public static native void comm_pcie_ipc_all_gather_launch_static_rank();
    /** comm/pcie_ipc_reduce_scatter.cuh:587 */
    public static native void comm_pcie_ipc_reduce_scatter_launch_static_rank();
}
