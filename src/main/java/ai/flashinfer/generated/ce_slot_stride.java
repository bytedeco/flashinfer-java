package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:151 (function). */
public final class ce_slot_stride implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_slot_stride(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_ce_ring.cuh:151 */
    public static native void comm_pcie_ipc_ce_ring_ce_slot_stride();
}
