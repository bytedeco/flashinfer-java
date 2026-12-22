package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:310 (function). */
public final class copy_engine_pair_barrier_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public copy_engine_pair_barrier_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:310 */
    public static native void comm_pcie_ipc_all_gather_copy_engine_pair_barrier_kernel();
}
