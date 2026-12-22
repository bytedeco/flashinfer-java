package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:178 (function). */
public final class fused_moe_bf16_wgmma_up_down_acc_body implements ai.flashinfer.NativeMappable {
    private final long address;
    public fused_moe_bf16_wgmma_up_down_acc_body(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:178 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_persistent_fused_moe_bf16_wgmma_up_down_acc_body();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem.cuh:163 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_fused_moe_bf16_wgmma_up_down_acc_body();
}
