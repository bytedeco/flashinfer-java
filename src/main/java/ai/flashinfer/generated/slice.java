package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/config.cuh:129 (function). */
public final class slice implements ai.flashinfer.NativeMappable {
    private final long address;
    public slice(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/config.cuh:129 */
    public static native void attention_mla_swa_sm90_config_slice();
}
