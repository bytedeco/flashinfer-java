package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:54 (function). */
public final class is_first_thread_in_group implements ai.flashinfer.NativeMappable {
    private final long address;
    public is_first_thread_in_group(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:54 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_warpgroup_is_first_thread_in_group();
}
