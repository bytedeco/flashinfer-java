package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:742 (function). */
public final class owner_pair_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public owner_pair_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:742 */
    public static native void comm_pcie_ipc_all_reduce_owner_pair_barrier();
}
