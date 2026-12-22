package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:872 (class). */
public final class PushOneshotParamData implements ai.flashinfer.NativeMappable {
    private final long address;
    public PushOneshotParamData(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long num_packs();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long rank_stride_packs();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long epoch_stride_packs();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long rank();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long max_blocks();
}
