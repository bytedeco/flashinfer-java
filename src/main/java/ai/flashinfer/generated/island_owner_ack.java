package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:779 (function). */
public final class island_owner_ack implements ai.flashinfer.NativeMappable {
    private final long address;
    public island_owner_ack(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:779 */
    public static native void comm_pcie_ipc_all_reduce_island_owner_ack();
}
