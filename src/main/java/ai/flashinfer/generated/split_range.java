package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:611 (function). */
public final class split_range implements ai.flashinfer.NativeMappable {
    private final long address;
    public split_range(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:611 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_split_range();
}
