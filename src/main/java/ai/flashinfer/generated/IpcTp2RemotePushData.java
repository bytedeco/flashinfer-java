package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:890 (class). */
public final class IpcTp2RemotePushData implements ai.flashinfer.NativeMappable {
    private final long address;
    public IpcTp2RemotePushData(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long num_packs();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long rank_stride_packs();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long rank();
}
