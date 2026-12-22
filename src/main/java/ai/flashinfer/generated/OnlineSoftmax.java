package ai.flashinfer.generated;

/** Generated from attention/hopper/attention_updater.cuh:167 (class). */
public final class OnlineSoftmax implements ai.flashinfer.NativeMappable {
    private final long address;
    public OnlineSoftmax(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/attention_updater.cuh. */
    public native long sm_scale_log2();
    /** attention/hopper/attention_updater.cuh:174 */
    public static native void attention_hopper_attention_updater_OnlineSoftmax();
    /** sampling.cuh:1742 */
    public static native void sampling_OnlineSoftmax();
}
