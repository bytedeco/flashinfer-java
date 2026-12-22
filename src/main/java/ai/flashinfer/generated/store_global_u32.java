package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:85 (function). */
public final class store_global_u32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_global_u32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:85 */
    public static native void comm_pcie_ipc_common_store_global_u32();
}
