package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:72 (function). */
public final class reduce_max implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce_max(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:72 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_warpgroup_reduce_max();
    /** attention/hopper/attention_updater.cuh:89 */
    public static native void attention_hopper_attention_updater_reduce_max();
    /** norm/ln_silu_headers.cuh:498 */
    public static native void norm_ln_silu_headers_reduce_max();
    /** norm/ln_silu_headers.cuh:516 */
    public static native void norm_ln_silu_headers_reduce_max_2();
}
