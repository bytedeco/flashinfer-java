package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:110 (function). */
public final class ce_add_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_add_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:110 */
    public static native void comm_pcie_ipc_ce_ring_ce_add_kernel();
}
