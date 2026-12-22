package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:99 (function). */
public final class load_acquire_system_u32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_acquire_system_u32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:99 */
    public static native void comm_pcie_ipc_common_load_acquire_system_u32();
}
