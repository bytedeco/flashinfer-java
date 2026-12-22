package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_reduce_scatter.cuh:140 (function). */
public final class accumulate_pack implements ai.flashinfer.NativeMappable {
    private final long address;
    public accumulate_pack(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_reduce_scatter.cuh:140 */
    public static native void comm_pcie_ipc_reduce_scatter_accumulate_pack();
}
