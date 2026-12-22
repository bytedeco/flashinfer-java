package ai.flashinfer.generated;

/** Generated from attention/hopper/attention_updater.cuh:143 (class). */
public final class DefaultUpdater implements ai.flashinfer.NativeMappable {
    private final long address;
    public DefaultUpdater(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/attention_updater.cuh:148 */
    public static native void attention_hopper_attention_updater_DefaultUpdater();
}
