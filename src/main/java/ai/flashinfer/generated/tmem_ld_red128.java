package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:455 (function). */
public final class tmem_ld_red128 implements ai.flashinfer.NativeMappable {
    private final long address;
    public tmem_ld_red128(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:455 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_tmem_ld_red128();
}
