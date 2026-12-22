package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:397 (function). */
public final class cluster_rank implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_rank(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:397 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_cluster_rank();
}
