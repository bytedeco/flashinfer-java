package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_reduce_scatter.cuh:642 (function). */
public final class reduce_scatter implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce_scatter(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_reduce_scatter.cuh:642 */
    public static native void comm_pcie_ipc_reduce_scatter_reduce_scatter();
}
