package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/pv.cuh:78 (function). */
public final class step implements ai.flashinfer.NativeMappable {
    private final long address;
    public step(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/pv.cuh:78 */
    public static native void attention_mla_swa_sm90_device_pv_step();
}
