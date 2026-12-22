package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:378 (function). */
public final class mbar_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:378 */
    public static native void comm_allreduce_fusion_ws2_specialized_mbar_wait();
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:238 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_mbar_wait();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:180 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_mbar_wait();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:212 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_mbar_wait();
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:594 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_mbar_wait();
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:2130 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_mbar_wait_2();
    /** gemm/mm_mxfp8_smallm_sm107.cuh:132 */
    public static native void gemm_mm_mxfp8_smallm_sm107_mbar_wait();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:474 */
    public static native void megamoe_sm120_mxfp4_mega_moe_mbar_wait();
    /** fused_moe/bf16_moe_decode_sm103.cuh:138 */
    public static native void fused_moe_bf16_moe_decode_sm103_mbar_wait();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1602 */
    public static native void fused_moe_bf16_moe_decode_sm103_mbar_wait_2();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1968 */
    public static native void fused_moe_bf16_moe_decode_sm103_mbar_wait_3();
}
