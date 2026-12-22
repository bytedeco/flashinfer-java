package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:534 (function). */
public final class ce_ring_all_reduce_island implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_ring_all_reduce_island(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:534 */
    public static native void comm_pcie_ipc_ce_ring_ce_ring_all_reduce_island();
}
