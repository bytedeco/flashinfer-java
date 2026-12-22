package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:536 (function). */
public final class flag_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public flag_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:536 */
    public static native void comm_pcie_ipc_all_reduce_flag_offset();
}
