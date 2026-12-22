package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:406 (function). */
public final class cluster_sync_dealloc implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_sync_dealloc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:406 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_cluster_sync_dealloc();
}
