package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:168 (function). */
public final class ce_ring_all_reduce_flat implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_ring_all_reduce_flat(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:168 */
    public static native void comm_pcie_ipc_ce_ring_ce_ring_all_reduce_flat();
}
