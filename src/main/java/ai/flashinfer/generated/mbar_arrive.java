package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:373 (function). */
public final class mbar_arrive implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_arrive(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:373 */
    public static native void comm_allreduce_fusion_ws2_specialized_mbar_arrive();
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:235 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_mbar_arrive();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:485 */
    public static native void megamoe_sm120_mxfp4_mega_moe_mbar_arrive();
    /** fused_moe/bf16_moe_decode_sm103.cuh:135 */
    public static native void fused_moe_bf16_moe_decode_sm103_mbar_arrive();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1599 */
    public static native void fused_moe_bf16_moe_decode_sm103_mbar_arrive_2();
    /** fused_moe/bf16_moe_decode_sm103.cuh:2030 */
    public static native void fused_moe_bf16_moe_decode_sm103_mbar_arrive_3();
}
