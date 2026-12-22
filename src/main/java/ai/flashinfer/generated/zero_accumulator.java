package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_reduce_scatter.cuh:132 (function). */
public final class zero_accumulator implements ai.flashinfer.NativeMappable {
    private final long address;
    public zero_accumulator(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_reduce_scatter.cuh:132 */
    public static native void comm_pcie_ipc_reduce_scatter_zero_accumulator();
}
