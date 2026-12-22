package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/tma.cuh:116 (function). */
public final class issue_base_kv_range_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_base_kv_range_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/tma.cuh:116 */
    public static native void attention_mla_swa_sm90_device_tma_issue_base_kv_range_async();
}
