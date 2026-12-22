package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:487 (function). */
public final class tmem_ld32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public tmem_ld32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:487 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_tmem_ld32();
}
