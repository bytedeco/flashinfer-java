package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/native_softmax.cuh:1 (function). */
public final class register_fragment_softmax implements ai.flashinfer.NativeMappable {
    private final long address;
    public register_fragment_softmax(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/native_softmax.cuh:1 */
    public static native void attention_mla_swa_sm90_device_native_softmax_register_fragment_softmax();
}
