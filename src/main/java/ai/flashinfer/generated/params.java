package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:112 (function). */
public final class params implements ai.flashinfer.NativeMappable {
    private final long address;
    public params(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/sm100_mla.hpp:112 */
    public static native void attention_blackwell_device_sm100_mla_params();
    /** attention/blackwell/device/fmha.hpp:79 */
    public static native void attention_blackwell_device_fmha_params();
}
