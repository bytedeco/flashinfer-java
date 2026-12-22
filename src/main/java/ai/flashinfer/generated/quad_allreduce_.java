package ai.flashinfer.generated;

/** Generated from attention/hopper/attention_updater.cuh:71 (function). */
public final class quad_allreduce_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public quad_allreduce_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/attention_updater.cuh:71 */
    public static native void attention_hopper_attention_updater_quad_allreduce_();
}
