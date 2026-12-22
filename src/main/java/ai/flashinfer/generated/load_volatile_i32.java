package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:269 (function). */
public final class load_volatile_i32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_volatile_i32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:269 */
    public static native void comm_pcie_ipc_all_reduce_load_volatile_i32();
    /** comm/pcie_ipc_all_reduce.cuh:644 */
    public static native void comm_pcie_ipc_all_reduce_load_volatile_i32_2();
}
