package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:465 (function). */
public final class has_pos_zero_pack implements ai.flashinfer.NativeMappable {
    private final long address;
    public has_pos_zero_pack(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:465 */
    public static native void comm_pcie_ipc_all_reduce_has_pos_zero_pack();
}
