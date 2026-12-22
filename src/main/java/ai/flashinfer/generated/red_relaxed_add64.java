package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:242 (function). */
public final class red_relaxed_add64 implements ai.flashinfer.NativeMappable {
    private final long address;
    public red_relaxed_add64(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/bf16_moe_decode_sm103.cuh:242 */
    public static native void fused_moe_bf16_moe_decode_sm103_red_relaxed_add64();
}
