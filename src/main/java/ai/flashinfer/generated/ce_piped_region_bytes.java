package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:316 (function). */
public final class ce_piped_region_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_piped_region_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:316 */
    public static native void comm_pcie_ipc_ce_ring_ce_piped_region_bytes();
}
