package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1183 (function). */
public final class sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1183 */
    public static native void comm_trtllm_allreduce_fusion_sync();
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:61 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_warpgroup_sync();
    /** norm/ln_silu_headers.cuh:628 */
    public static native void norm_ln_silu_headers_sync();
}
