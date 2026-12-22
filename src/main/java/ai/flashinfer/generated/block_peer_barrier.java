package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:274 (function). */
public final class block_peer_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public block_peer_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:274 */
    public static native void comm_pcie_ipc_all_gather_block_peer_barrier();
}
