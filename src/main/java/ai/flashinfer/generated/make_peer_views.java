package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2222 (function). */
public final class make_peer_views implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_peer_views(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:2222 */
    public static native void comm_pcie_ipc_all_reduce_make_peer_views();
    /** comm/pcie_ipc_all_gather.cuh:189 */
    public static native void comm_pcie_ipc_all_gather_make_peer_views();
    /** comm/pcie_ipc_reduce_scatter.cuh:240 */
    public static native void comm_pcie_ipc_reduce_scatter_make_peer_views();
}
