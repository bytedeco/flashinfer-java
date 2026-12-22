package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:163 (function). */
public final class store_release_i32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_release_i32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:163 */
    public static native void comm_pcie_ipc_all_reduce_store_release_i32();
}
