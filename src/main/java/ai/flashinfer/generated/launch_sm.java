package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:583 (function). */
public final class launch_sm implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_sm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:583 */
    public static native void comm_pcie_ipc_all_gather_launch_sm();
}
