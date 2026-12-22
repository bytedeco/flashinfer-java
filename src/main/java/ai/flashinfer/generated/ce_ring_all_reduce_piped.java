package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:416 (function). */
public final class ce_ring_all_reduce_piped implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_ring_all_reduce_piped(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:416 */
    public static native void comm_pcie_ipc_ce_ring_ce_ring_all_reduce_piped();
}
