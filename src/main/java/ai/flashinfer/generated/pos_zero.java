package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:429 (function). */
public final class pos_zero implements ai.flashinfer.NativeMappable {
    private final long address;
    public pos_zero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:429 */
    public static native void comm_pcie_ipc_all_reduce_pos_zero();
}
