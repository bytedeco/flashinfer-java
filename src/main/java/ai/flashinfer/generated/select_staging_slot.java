package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:178 (function). */
public final class select_staging_slot implements ai.flashinfer.NativeMappable {
    private final long address;
    public select_staging_slot(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:178 */
    public static native void comm_pcie_ipc_common_select_staging_slot();
    /** comm/pcie_ipc_reduce_scatter.cuh:284 */
    public static native void comm_pcie_ipc_reduce_scatter_select_staging_slot();
}
