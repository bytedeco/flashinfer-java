package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_reduce_scatter.cuh:301 (function). */
public final class block_mask_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public block_mask_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_reduce_scatter.cuh:301 */
    public static native void comm_pcie_ipc_reduce_scatter_block_mask_barrier();
}
