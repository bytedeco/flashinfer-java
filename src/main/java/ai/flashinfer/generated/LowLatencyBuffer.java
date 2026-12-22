package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/config.hpp:24 (class). */
public final class LowLatencyBuffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public LowLatencyBuffer(long address) { this.address = address; }
    @Override public long address() { return address; }
}
