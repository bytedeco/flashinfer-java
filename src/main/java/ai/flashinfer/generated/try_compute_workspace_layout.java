package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:93 (function). */
public final class try_compute_workspace_layout implements ai.flashinfer.NativeMappable {
    private final long address;
    public try_compute_workspace_layout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:93 */
    public static native void comm_pcie_ipc_all_gather_try_compute_workspace_layout();
    /** comm/pcie_ipc_reduce_scatter.cuh:162 */
    public static native void comm_pcie_ipc_reduce_scatter_try_compute_workspace_layout();
}
