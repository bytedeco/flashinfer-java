package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_channels.cuh:830 (class). */
public final class GinOpaqueDispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public GinOpaqueDispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
}
