package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:1017 (function). */
public final class rsag_owner_for_pack implements ai.flashinfer.NativeMappable {
    private final long address;
    public rsag_owner_for_pack(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:1017 */
    public static native void comm_pcie_ipc_all_reduce_rsag_owner_for_pack();
}
