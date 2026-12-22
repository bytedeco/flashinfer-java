package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:171 (function). */
public final class load_acquire_i32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_acquire_i32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:171 */
    public static native void comm_pcie_ipc_all_reduce_load_acquire_i32();
}
