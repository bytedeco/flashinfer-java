package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:80 (function). */
public final class reduce_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:80 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_warpgroup_reduce_sum();
    /** attention/hopper/attention_updater.cuh:96 */
    public static native void attention_hopper_attention_updater_reduce_sum();
}
