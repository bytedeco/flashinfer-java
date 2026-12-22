package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:127 (function). */
public final class fence_system implements ai.flashinfer.NativeMappable {
    private final long address;
    public fence_system(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:127 */
    public static native void comm_pcie_ipc_common_fence_system();
}
