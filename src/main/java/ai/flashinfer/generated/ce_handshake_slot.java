package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:89 (function). */
public final class ce_handshake_slot implements ai.flashinfer.NativeMappable {
    private final long address;
    public ce_handshake_slot(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:89 */
    public static native void comm_pcie_ipc_all_reduce_ce_handshake_slot();
}
