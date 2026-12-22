package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:523 (function). */
public final class store_u4_volatile implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_u4_volatile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:523 */
    public static native void comm_pcie_ipc_all_reduce_store_u4_volatile();
}
