package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:237 (function). */
public final class barrier_record implements ai.flashinfer.NativeMappable {
    private final long address;
    public barrier_record(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:237 */
    public static native void comm_pcie_ipc_all_gather_barrier_record();
    /** comm/pcie_ipc_reduce_scatter.cuh:290 */
    public static native void comm_pcie_ipc_reduce_scatter_barrier_record();
}
