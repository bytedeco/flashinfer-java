package ai.flashinfer.generated;

/** Generated from megamoe/sm120_mxfp4_mega_moe.cuh:273 (function). */
public final class gtime implements ai.flashinfer.NativeMappable {
    private final long address;
    public gtime(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/sm120_mxfp4_mega_moe.cuh:273 */
    public static native void megamoe_sm120_mxfp4_mega_moe_gtime();
    /** fused_moe/bf16_moe_decode_sm103.cuh:115 */
    public static native void fused_moe_bf16_moe_decode_sm103_gtime();
}
