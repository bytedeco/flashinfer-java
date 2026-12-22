package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_gemv.cuh:318 (function). */
public final class launch_fused_moe_kernel_up_down_acc_gemv implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_fused_moe_kernel_up_down_acc_gemv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_gemv.cuh:318 */
    public static native void colonels_fused_moe_bf16_up_down_acc_gemv_launch_fused_moe_kernel_up_down_acc_gemv();
}
