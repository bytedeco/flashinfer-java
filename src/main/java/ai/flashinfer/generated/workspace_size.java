package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2202 (function). */
public final class workspace_size implements ai.flashinfer.NativeMappable {
    private final long address;
    public workspace_size(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:2202 */
    public static native void comm_pcie_ipc_all_reduce_workspace_size();
}
