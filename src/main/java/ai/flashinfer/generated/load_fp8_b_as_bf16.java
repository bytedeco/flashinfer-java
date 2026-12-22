package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:678 (function). */
public final class load_fp8_b_as_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_fp8_b_as_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:678 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_load_fp8_b_as_bf16();
}
