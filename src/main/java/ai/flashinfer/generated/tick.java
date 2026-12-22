package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:243 (function). */
public final class tick implements ai.flashinfer.NativeMappable {
    private final long address;
    public tick(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:243 */
    public static native void comm_pcie_ipc_all_reduce_tick();
}
