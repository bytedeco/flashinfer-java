package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:171 (function). */
public final class reverse implements ai.flashinfer.NativeMappable {
    private final long address;
    public reverse(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:171 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_persistent_reverse();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem.cuh:156 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_reverse();
}
