package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/softmax.cuh:163 (function). */
public final class run_m32_p0_softmax_helper implements ai.flashinfer.NativeMappable {
    private final long address;
    public run_m32_p0_softmax_helper(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/softmax.cuh:163 */
    public static native void attention_mla_swa_sm90_device_softmax_run_m32_p0_softmax_helper();
}
