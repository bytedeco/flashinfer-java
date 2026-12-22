package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_persistent.cuh:44 (function). */
public final class smem_overlay_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem_overlay_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_persistent.cuh:44 */
    public static native void colonels_fused_moe_bf16_up_down_acc_persistent_smem_overlay_offset();
    /** colonels/fused_moe_bf16_up_down_acc.cuh:42 */
    public static native void colonels_fused_moe_bf16_up_down_acc_smem_overlay_offset();
}
