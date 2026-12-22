package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/sync.cuh:23 (function). */
public final class m32_p0_qk_warpgroup_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public m32_p0_qk_warpgroup_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/sync.cuh:23 */
    public static native void attention_mla_swa_sm90_device_sync_m32_p0_qk_warpgroup_barrier();
}
