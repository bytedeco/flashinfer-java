package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:153 (function). */
public final class maximum_active_blocks implements ai.flashinfer.NativeMappable {
    private final long address;
    public maximum_active_blocks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/sm100_mla.hpp:153 */
    public static native void attention_blackwell_device_sm100_mla_maximum_active_blocks();
    /** attention/blackwell/device/fmha.hpp:101 */
    public static native void attention_blackwell_device_fmha_maximum_active_blocks();
}
