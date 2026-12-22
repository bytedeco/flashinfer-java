package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_device.cuh:26 (class). */
public final class GinLaunch implements ai.flashinfer.NativeMappable {
    private final long address;
    public GinLaunch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/rdma_moe_alltoall/kernels/gin_device.cuh. */
    public native long comm();
    /** Mapped field from comm/rdma_moe_alltoall/kernels/gin_device.cuh. */
    public native long window();
    /** Mapped field from comm/rdma_moe_alltoall/kernels/gin_device.cuh. */
    public native long signal_base();
}
