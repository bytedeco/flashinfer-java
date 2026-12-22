package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_memop.cuh:26 (function). */
public final class ce_binary_wait_clear implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_binary_wait_clear(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_memop.cuh:26 */
    public static native void comm_pcie_ipc_ce_memop_ce_binary_wait_clear();
}
