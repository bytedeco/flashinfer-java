package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:83 (function). */
public final class ce_publish_flag_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_publish_flag_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:83 */
    public static native void comm_pcie_ipc_ce_ring_ce_publish_flag_kernel();
}
