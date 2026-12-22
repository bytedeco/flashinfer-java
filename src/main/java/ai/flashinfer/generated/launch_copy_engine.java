package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:509 (function). */
public final class launch_copy_engine implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_copy_engine(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:509 */
    public static native void comm_pcie_ipc_all_gather_launch_copy_engine();
}
