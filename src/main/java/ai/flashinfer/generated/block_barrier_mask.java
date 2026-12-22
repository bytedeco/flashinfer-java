package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:692 (function). */
public final class block_barrier_mask implements ai.flashinfer.NativeMappable {
    private final long address;
    public block_barrier_mask(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:692 */
    public static native void comm_pcie_ipc_all_reduce_block_barrier_mask();
}
