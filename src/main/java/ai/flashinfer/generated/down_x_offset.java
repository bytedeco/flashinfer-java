package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_sm100_smem.cuh:98 (function). */
public final class down_x_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public down_x_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_sm100_smem.cuh:98 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_smem_down_x_offset();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_smem_persistent.cuh:96 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_smem_persistent_down_x_offset();
}
