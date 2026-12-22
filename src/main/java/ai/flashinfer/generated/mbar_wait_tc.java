package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:276 (function). */
public final class mbar_wait_tc implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_wait_tc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:276 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_mbar_wait_tc();
}
