package ai.flashinfer.generated;

/** Generated from attention/state.cuh:44 (function). */
public final class get_lse implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_lse(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/state.cuh:44 */
    public static native void attention_state_get_lse();
    /** attention/hopper/attention_updater.cuh:149 */
    public static native void attention_hopper_attention_updater_get_lse();
    /** attention/hopper/attention_updater.cuh:178 */
    public static native void attention_hopper_attention_updater_get_lse_2();
}
