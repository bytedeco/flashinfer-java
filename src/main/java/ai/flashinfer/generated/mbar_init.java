package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:361 (function). */
public final class mbar_init implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_init(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:361 */
    public static native void comm_allreduce_fusion_ws2_specialized_mbar_init();
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:228 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_mbar_init();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:177 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_mbar_init();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:209 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_mbar_init();
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:585 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_mbar_init();
    /** fused_moe/bf16_moe_decode_sm103.cuh:128 */
    public static native void fused_moe_bf16_moe_decode_sm103_mbar_init();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1592 */
    public static native void fused_moe_bf16_moe_decode_sm103_mbar_init_2();
}
