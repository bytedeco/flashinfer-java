package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/softmax.cuh:11 (function). */
public final class softmax_ordered_warp_max implements ai.flashinfer.NativeMappable {
    private final long address;
    public softmax_ordered_warp_max(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/softmax.cuh:11 */
    public static native void attention_mla_swa_sm90_device_softmax_softmax_ordered_warp_max();
}
