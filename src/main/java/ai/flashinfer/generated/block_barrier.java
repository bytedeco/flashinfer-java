package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:667 (function). */
public final class block_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public block_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:667 */
    public static native void comm_pcie_ipc_all_reduce_block_barrier();
    /** comm/trtllm_allreduce.cuh:308 */
    public static native void comm_trtllm_allreduce_block_barrier();
}
