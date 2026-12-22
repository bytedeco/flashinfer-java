package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:151 (function). */
public final class store_global_volatile_u4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_global_volatile_u4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:151 */
    public static native void comm_pcie_ipc_common_store_global_volatile_u4();
}
