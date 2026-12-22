package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:311 (function). */
public final class packed_add_u4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public packed_add_u4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:311 */
    public static native void comm_pcie_ipc_all_reduce_packed_add_u4();
}
