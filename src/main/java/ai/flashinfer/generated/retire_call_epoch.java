package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:166 (function). */
public final class retire_call_epoch implements ai.flashinfer.NativeMappable {
    private final long address;
    public retire_call_epoch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:166 */
    public static native void comm_pcie_ipc_common_retire_call_epoch();
}
