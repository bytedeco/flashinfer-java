package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:1652 (function). */
public final class ld_acquire_cta_s implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_acquire_cta_s(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/bf16_moe_decode_sm103.cuh:1652 */
    public static native void fused_moe_bf16_moe_decode_sm103_ld_acquire_cta_s();
}
