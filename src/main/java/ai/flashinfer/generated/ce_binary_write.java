package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:474 (function). */
public final class ce_binary_write implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_binary_write(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:474 */
    public static native void comm_pcie_ipc_ce_ring_ce_binary_write();
    /** comm/pcie_ipc_ce_memop.cuh:20 */
    public static native void comm_pcie_ipc_ce_memop_ce_binary_write();
}
