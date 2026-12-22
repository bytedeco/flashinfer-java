package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/config.hpp:117 (function). */
public final class get_low_latency_rdma_size_hint implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_low_latency_rdma_size_hint(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/config.hpp:117 */
    public static native void comm_rdma_moe_alltoall_config_get_low_latency_rdma_size_hint();
}
