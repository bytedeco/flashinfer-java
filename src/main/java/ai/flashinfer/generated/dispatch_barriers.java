package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:1000 (function). */
public final class dispatch_barriers implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatch_barriers(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:1000 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_persistent_dispatch_barriers();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem.cuh:884 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_dispatch_barriers();
}
