package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:348 (function). */
public final class ce_piped_geometry implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_piped_geometry(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:348 */
    public static native void comm_pcie_ipc_ce_ring_ce_piped_geometry();
}
