package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:358 (function). */
public final class reduce_u4_fp32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce_u4_fp32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:358 */
    public static native void comm_pcie_ipc_all_reduce_reduce_u4_fp32();
}
