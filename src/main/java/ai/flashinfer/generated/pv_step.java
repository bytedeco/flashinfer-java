package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/pv.cuh:4 (function). */
public final class pv_step implements ai.flashinfer.NativeMappable {
    private final long address;
    public pv_step(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/pv.cuh:4 */
    public static native void attention_mla_swa_sm90_device_pv_pv_step();
}
