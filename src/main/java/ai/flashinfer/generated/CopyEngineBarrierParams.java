package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:220 (class). */
public final class CopyEngineBarrierParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public CopyEngineBarrierParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long rank();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long counter_base_word();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long flag_base_word();
}
