package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:200 (function). */
public final class generation_reached implements ai.flashinfer.NativeMappable {
    private final long address;
    public generation_reached(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:200 */
    public static native void comm_pcie_ipc_all_reduce_generation_reached();
}
