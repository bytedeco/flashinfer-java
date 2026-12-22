package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:260 (function). */
public final class mbar_wait_cluster implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_wait_cluster(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:260 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_mbar_wait_cluster();
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:1525 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_mbar_wait_cluster_2();
}
