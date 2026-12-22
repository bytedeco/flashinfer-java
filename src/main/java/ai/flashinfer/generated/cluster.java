package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:273 (function). */
public final class cluster implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/sm100_mla.hpp:273 */
    public static native void attention_blackwell_device_sm100_mla_cluster();
    /** attention/blackwell/device/fmha.hpp:197 */
    public static native void attention_blackwell_device_fmha_cluster();
}
