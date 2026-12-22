package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:231 (function). */
public final class staging_base implements ai.flashinfer.NativeMappable {
    private final long address;
    public staging_base(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:231 */
    public static native void comm_pcie_ipc_all_gather_staging_base();
    /** comm/pcie_ipc_reduce_scatter.cuh:274 */
    public static native void comm_pcie_ipc_reduce_scatter_staging_base();
}
