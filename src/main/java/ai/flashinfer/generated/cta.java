package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2306 (function). */
public final class cta implements ai.flashinfer.NativeMappable {
    private final long address;
    public cta(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:2306 */
    public static native void comm_pcie_ipc_all_reduce_cta();
}
