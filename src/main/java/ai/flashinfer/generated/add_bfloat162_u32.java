package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:304 (function). */
public final class add_bfloat162_u32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public add_bfloat162_u32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:304 */
    public static native void comm_pcie_ipc_all_reduce_add_bfloat162_u32();
}
