package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:514 (function). */
public final class load_u4_volatile implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_u4_volatile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:514 */
    public static native void comm_pcie_ipc_all_reduce_load_u4_volatile();
}
