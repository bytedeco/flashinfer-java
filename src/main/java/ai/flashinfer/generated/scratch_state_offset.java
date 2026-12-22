package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:565 (function). */
public final class scratch_state_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public scratch_state_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:565 */
    public static native void comm_pcie_ipc_all_reduce_scratch_state_offset();
}
