package ai.flashinfer.generated;

/** Generated from megamoe/sm120_mxfp4_mega_moe.cuh:284 (function). */
public final class ld_acquire_gpu implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_acquire_gpu(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/sm120_mxfp4_mega_moe.cuh:284 */
    public static native void megamoe_sm120_mxfp4_mega_moe_ld_acquire_gpu();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1647 */
    public static native void fused_moe_bf16_moe_decode_sm103_ld_acquire_gpu();
}
