package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:581 (function). */
public final class active_tiles implements ai.flashinfer.NativeMappable {
    private final long address;
    public active_tiles(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:581 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_active_tiles();
}
