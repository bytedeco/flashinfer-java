package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_gemv.cuh:22 (function). */
public final class vec_fma_bf16_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public vec_fma_bf16_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_gemv.cuh:22 */
    public static native void colonels_fused_moe_bf16_up_down_acc_gemv_vec_fma_bf16_bf16();
}
