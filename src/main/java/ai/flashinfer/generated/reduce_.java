package ai.flashinfer.generated;

/** Generated from attention/hopper/attention_updater.cuh:81 (function). */
public final class reduce_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/attention_updater.cuh:81 */
    public static native void attention_hopper_attention_updater_reduce_();
}
