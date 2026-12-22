package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/tma.cuh:9 (function). */
public final class launch_kv_tma implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_kv_tma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/tma.cuh:9 */
    public static native void attention_mla_swa_sm90_device_tma_launch_kv_tma();
}
