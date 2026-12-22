package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:182 (function). */
public final class unpack_bf implements ai.flashinfer.NativeMappable {
    private final long address;
    public unpack_bf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:182 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_unpack_bf();
}
