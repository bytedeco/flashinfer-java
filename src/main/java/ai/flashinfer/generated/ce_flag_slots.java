package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:88 (function). */
public final class ce_flag_slots implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_flag_slots(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:88 */
    public static native void comm_pcie_ipc_all_reduce_ce_flag_slots();
}
