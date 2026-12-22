package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2159 (function). */
public final class compute_workspace_layout implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_workspace_layout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:2159 */
    public static native void comm_pcie_ipc_all_reduce_compute_workspace_layout();
}
