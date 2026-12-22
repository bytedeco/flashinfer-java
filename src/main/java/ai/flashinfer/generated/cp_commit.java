package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:100 (function). */
public final class cp_commit implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp_commit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:100 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_cp_commit();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:43 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_cp_commit();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:64 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_cp_commit();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:90 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_decode_kernel_cp_commit();
}
