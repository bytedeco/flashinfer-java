package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:495 (function). */
public final class make_copy_engine_barrier_params implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_copy_engine_barrier_params(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:495 */
    public static native void comm_pcie_ipc_all_gather_make_copy_engine_barrier_params();
}
