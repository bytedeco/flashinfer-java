package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_ce_ring.cuh:50 (class). */
public final class CeResources implements ai.flashinfer.NativeMappable {
    private final long address;
    public CeResources(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/pcie_ipc_ce_ring.cuh. */
    public native long memop_enabled();
    /** Mapped field from comm/pcie_ipc_ce_ring.cuh. */
    public native long copy_stream();
    /** Mapped field from comm/pcie_ipc_ce_ring.cuh. */
    public native long flag_stream();
    /** Mapped field from comm/pcie_ipc_ce_ring.cuh. */
    public native long input_ready();
    /** Mapped field from comm/pcie_ipc_ce_ring.cuh. */
    public native long copy_done();
    /** Mapped field from comm/pcie_ipc_ce_ring.cuh. */
    public native long flag_done();
    /** Mapped field from comm/pcie_ipc_ce_ring.cuh. */
    public native long piped_slot_bytes();
    /** Mapped field from comm/pcie_ipc_ce_ring.cuh. */
    public native long slow_hops();
}
