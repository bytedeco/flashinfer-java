package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:94 (function). */
public final class ce_wait_flag_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_wait_flag_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:94 */
    public static native void comm_pcie_ipc_ce_ring_ce_wait_flag_kernel();
}
