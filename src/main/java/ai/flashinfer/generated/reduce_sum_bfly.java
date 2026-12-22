package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_gemv.cuh:53 (function). */
public final class reduce_sum_bfly implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce_sum_bfly(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_gemv.cuh:53 */
    public static native void colonels_fused_moe_bf16_up_down_acc_gemv_reduce_sum_bfly();
}
