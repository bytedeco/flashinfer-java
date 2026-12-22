package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:141 (function). */
public final class pdl_grid_sync_const implements ai.flashinfer.NativeMappable {
    private final long address;
    public pdl_grid_sync_const(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:141 */
    public static native void comm_pcie_ipc_all_reduce_pdl_grid_sync_const();
}
