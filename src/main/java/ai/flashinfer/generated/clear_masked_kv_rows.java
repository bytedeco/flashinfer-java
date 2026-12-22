package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/qk.cuh:54 (function). */
public final class clear_masked_kv_rows implements ai.flashinfer.NativeMappable {
    private final long address;
    public clear_masked_kv_rows(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/qk.cuh:54 */
    public static native void attention_mla_swa_sm90_device_qk_clear_masked_kv_rows();
}
