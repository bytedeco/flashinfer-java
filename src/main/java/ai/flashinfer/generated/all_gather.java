package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:598 (function). */
public final class all_gather implements ai.flashinfer.NativeMappable {
    private final long address;
    public all_gather(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:598 */
    public static native void comm_pcie_ipc_all_gather_all_gather();
}
