package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:1673 (function). */
public final class fence_acq_rel_gpu implements ai.flashinfer.NativeMappable {
    private final long address;
    public fence_acq_rel_gpu(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/bf16_moe_decode_sm103.cuh:1673 */
    public static native void fused_moe_bf16_moe_decode_sm103_fence_acq_rel_gpu();
}
