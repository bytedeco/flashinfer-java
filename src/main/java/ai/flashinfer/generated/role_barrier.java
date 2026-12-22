package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/sync.cuh:9 (function). */
public final class role_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public role_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/sync.cuh:9 */
    public static native void attention_mla_swa_sm90_device_sync_role_barrier();
}
