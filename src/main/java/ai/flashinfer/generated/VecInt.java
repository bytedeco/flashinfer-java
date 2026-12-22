package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:28 (class). */
public final class VecInt implements ai.flashinfer.NativeMappable {
    private final long address;
    public VecInt(long address) { this.address = address; }
    @Override public long address() { return address; }
}
