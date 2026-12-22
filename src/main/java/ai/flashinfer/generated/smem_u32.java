package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:357 (function). */
public final class smem_u32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem_u32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:357 */
    public static native void comm_allreduce_fusion_ws2_specialized_smem_u32();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:471 */
    public static native void megamoe_sm120_mxfp4_mega_moe_smem_u32();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:99 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_smem_u32();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:96 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_smem_u32();
    /** fused_moe/bf16_moe_decode_sm103.cuh:125 */
    public static native void fused_moe_bf16_moe_decode_sm103_smem_u32();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1589 */
    public static native void fused_moe_bf16_moe_decode_sm103_smem_u32_2();
}
