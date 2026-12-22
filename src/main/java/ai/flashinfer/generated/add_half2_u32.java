package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:297 (function). */
public final class add_half2_u32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public add_half2_u32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:297 */
    public static native void comm_pcie_ipc_all_reduce_add_half2_u32();
}
