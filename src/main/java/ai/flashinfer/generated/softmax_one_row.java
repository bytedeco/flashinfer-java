package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/softmax.cuh:22 (function). */
public final class softmax_one_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public softmax_one_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/softmax.cuh:22 */
    public static native void attention_mla_swa_sm90_device_softmax_softmax_one_row();
}
