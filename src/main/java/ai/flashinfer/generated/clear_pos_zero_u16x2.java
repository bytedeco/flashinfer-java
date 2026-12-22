package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:485 (function). */
public final class clear_pos_zero_u16x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public clear_pos_zero_u16x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:485 */
    public static native void comm_pcie_ipc_all_reduce_clear_pos_zero_u16x2();
}
