package ai.flashinfer.generated;

/** Generated from attention/hopper/attention_updater.cuh:54 (function). */
public final class thread_reduce_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public thread_reduce_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/attention_updater.cuh:54 */
    public static native void attention_hopper_attention_updater_thread_reduce_();
}
