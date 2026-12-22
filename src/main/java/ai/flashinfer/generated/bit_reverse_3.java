package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:507 (function). */
public final class bit_reverse_3 implements ai.flashinfer.NativeMappable {
    private final long address;
    public bit_reverse_3(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_gather.cuh:507 */
    public static native void comm_pcie_ipc_all_gather_bit_reverse_3();
}
