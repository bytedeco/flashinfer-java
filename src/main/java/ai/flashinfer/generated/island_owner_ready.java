package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:759 (function). */
public final class island_owner_ready implements ai.flashinfer.NativeMappable {
    private final long address;
    public island_owner_ready(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:759 */
    public static native void comm_pcie_ipc_all_reduce_island_owner_ready();
}
