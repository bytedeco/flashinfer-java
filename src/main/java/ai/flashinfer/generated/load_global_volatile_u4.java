package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_common.cuh:143 (function). */
public final class load_global_volatile_u4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_global_volatile_u4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_common.cuh:143 */
    public static native void comm_pcie_ipc_common_load_global_volatile_u4();
}
