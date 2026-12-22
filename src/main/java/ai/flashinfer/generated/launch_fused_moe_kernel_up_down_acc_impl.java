package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_w8a8_up_down_acc.cuh:566 (function). */
public final class launch_fused_moe_kernel_up_down_acc_impl implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_fused_moe_kernel_up_down_acc_impl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_w8a8_up_down_acc.cuh:566 */
    public static native void colonels_fused_moe_w8a8_up_down_acc_launch_fused_moe_kernel_up_down_acc_impl();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:836 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_persistent_launch_fused_moe_kernel_up_down_acc_impl();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem.cuh:719 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_launch_fused_moe_kernel_up_down_acc_impl();
    /** colonels/fused_moe_w8a8_up_down_acc_persistent.cuh:912 */
    public static native void colonels_fused_moe_w8a8_up_down_acc_persistent_launch_fused_moe_kernel_up_down_acc_impl();
}
