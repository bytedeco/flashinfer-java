package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:634 (function). */
public final class advance_scratch_epoch implements ai.flashinfer.NativeMappable {
    private final long address;
    public advance_scratch_epoch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:634 */
    public static native void comm_pcie_ipc_all_reduce_advance_scratch_epoch();
}
