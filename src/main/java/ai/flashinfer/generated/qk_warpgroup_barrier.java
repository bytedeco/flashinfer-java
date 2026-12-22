package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/native_softmax.cuh:48 (function). */
public final class qk_warpgroup_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public qk_warpgroup_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/native_softmax.cuh:48 */
    public static native void attention_mla_swa_sm90_device_native_softmax_qk_warpgroup_barrier();
    /** attention/mla_swa_sm90/device/native_softmax.cuh:64 */
    public static native void attention_mla_swa_sm90_device_native_softmax_qk_warpgroup_barrier_2();
    /** attention/mla_swa_sm90/device/native_softmax.cuh:100 */
    public static native void attention_mla_swa_sm90_device_native_softmax_qk_warpgroup_barrier_3();
    /** attention/mla_swa_sm90/device/sync.cuh:11 */
    public static native void attention_mla_swa_sm90_device_sync_qk_warpgroup_barrier();
}
