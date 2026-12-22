package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:529 (function). */
public final class phase_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public phase_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:529 */
    public static native void comm_pcie_ipc_all_reduce_phase_offset();
}
