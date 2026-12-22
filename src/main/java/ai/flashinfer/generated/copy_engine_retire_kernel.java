package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:331 (function). */
public final class copy_engine_retire_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public copy_engine_retire_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:331 */
    public static native void comm_pcie_ipc_all_gather_copy_engine_retire_kernel();
}
