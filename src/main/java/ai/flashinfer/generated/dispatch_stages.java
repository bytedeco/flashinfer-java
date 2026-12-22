package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_sm100_tmem.cuh:552 (function). */
public final class dispatch_stages implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatch_stages(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_sm100_tmem.cuh:552 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_tmem_dispatch_stages();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_smem.cuh:633 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_smem_dispatch_stages();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:1015 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_persistent_dispatch_stages();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_smem_persistent.cuh:691 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_smem_persistent_dispatch_stages();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem.cuh:899 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_dispatch_stages();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_tmem_persistent.cuh:578 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_tmem_persistent_dispatch_stages();
}
