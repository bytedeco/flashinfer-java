package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_sm100_smem_persistent.cuh:677 (function). */
public final class dispatch_stages_impl implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatch_stages_impl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_bf16_up_down_acc_sm100_smem_persistent.cuh:677 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_smem_persistent_dispatch_stages_impl();
}
