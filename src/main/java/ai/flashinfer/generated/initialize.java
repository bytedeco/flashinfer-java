package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:188 (function). */
public final class initialize implements ai.flashinfer.NativeMappable {
    private final long address;
    public initialize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/sm100_mla.hpp:188 */
    public static native void attention_blackwell_device_sm100_mla_initialize();
    /** attention/blackwell/device/fmha.hpp:136 */
    public static native void attention_blackwell_device_fmha_initialize();
}
