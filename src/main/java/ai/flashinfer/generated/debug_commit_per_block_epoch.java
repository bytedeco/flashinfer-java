package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:623 (function). */
public final class debug_commit_per_block_epoch implements ai.flashinfer.NativeMappable {
    private final long address;
    public debug_commit_per_block_epoch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:623 */
    public static native void comm_pcie_ipc_all_reduce_debug_commit_per_block_epoch();
}
