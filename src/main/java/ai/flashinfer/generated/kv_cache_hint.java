package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/tma.cuh:2 (function). */
public final class kv_cache_hint implements ai.flashinfer.NativeMappable {
    private final long address;
    public kv_cache_hint(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/tma.cuh:2 */
    public static native void attention_mla_swa_sm90_device_tma_kv_cache_hint();
}
