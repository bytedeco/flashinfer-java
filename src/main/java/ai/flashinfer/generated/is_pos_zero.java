package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:421 (function). */
public final class is_pos_zero implements ai.flashinfer.NativeMappable {
    private final long address;
    public is_pos_zero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:421 */
    public static native void comm_pcie_ipc_all_reduce_is_pos_zero();
}
