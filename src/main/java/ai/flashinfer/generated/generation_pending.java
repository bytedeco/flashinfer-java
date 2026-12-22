package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:120 (function). */
public final class generation_pending implements ai.flashinfer.NativeMappable {
    private final long address;
    public generation_pending(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:120 */
    public static native void comm_pcie_ipc_common_generation_pending();
}
