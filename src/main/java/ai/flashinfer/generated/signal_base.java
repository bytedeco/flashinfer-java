package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:227 (function). */
public final class signal_base implements ai.flashinfer.NativeMappable {
    private final long address;
    public signal_base(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:227 */
    public static native void comm_pcie_ipc_all_gather_signal_base();
    /** comm/pcie_ipc_reduce_scatter.cuh:270 */
    public static native void comm_pcie_ipc_reduce_scatter_signal_base();
}
