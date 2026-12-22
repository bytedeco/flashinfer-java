package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/tma.cuh:48 (function). */
public final class issue_kv_tma_stream implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_kv_tma_stream(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/tma.cuh:48 */
    public static native void attention_mla_swa_sm90_device_tma_issue_kv_tma_stream();
}
