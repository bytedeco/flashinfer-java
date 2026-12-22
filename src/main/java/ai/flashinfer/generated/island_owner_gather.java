package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:720 (function). */
public final class island_owner_gather implements ai.flashinfer.NativeMappable {
    private final long address;
    public island_owner_gather(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:720 */
    public static native void comm_pcie_ipc_all_reduce_island_owner_gather();
}
