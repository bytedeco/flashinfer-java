package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:279 (function). */
public final class from_float implements ai.flashinfer.NativeMappable {
    private final long address;
    public from_float(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:279 */
    public static native void comm_pcie_ipc_all_reduce_from_float();
    /** comm/pcie_ipc_reduce_scatter.cuh:114 */
    public static native void comm_pcie_ipc_reduce_scatter_from_float();
    /** comm/pcie_ipc_reduce_scatter.cuh:120 */
    public static native void comm_pcie_ipc_reduce_scatter_from_float_2();
    /** comm/pcie_ipc_reduce_scatter.cuh:128 */
    public static native void comm_pcie_ipc_reduce_scatter_from_float_3();
}
