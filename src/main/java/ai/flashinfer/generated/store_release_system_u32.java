package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:109 (function). */
public final class store_release_system_u32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_release_system_u32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:109 */
    public static native void comm_pcie_ipc_common_store_release_system_u32();
}
