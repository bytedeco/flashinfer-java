package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:113 (function). */
public final class set_split_kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public set_split_kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/sm100_mla.hpp:113 */
    public static native void attention_blackwell_device_sm100_mla_set_split_kv();
}
