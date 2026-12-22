package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2289 (function). */
public final class all_reduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public all_reduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:2289 */
    public static native void comm_pcie_ipc_all_reduce_all_reduce();
}
