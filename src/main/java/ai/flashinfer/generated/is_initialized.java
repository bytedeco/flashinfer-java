package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:88 (function). */
public final class is_initialized implements ai.flashinfer.NativeMappable {
    private final long address;
    public is_initialized(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/sm100_mla.hpp:88 */
    public static native void attention_blackwell_device_sm100_mla_is_initialized();
    /** attention/blackwell/device/fmha.hpp:70 */
    public static native void attention_blackwell_device_fmha_is_initialized();
}
