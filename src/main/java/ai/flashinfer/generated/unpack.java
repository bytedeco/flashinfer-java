package ai.flashinfer.generated;

/** Generated from fused_qk_norm_rope.cuh:53 (function). */
public final class unpack implements ai.flashinfer.NativeMappable {
    private final long address;
    public unpack(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_qk_norm_rope.cuh:53 */
    public static native void fused_qk_norm_rope_unpack();
    /** fused_qk_norm_rope.cuh:61 */
    public static native void fused_qk_norm_rope_unpack_2();
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:61 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_unpack();
}
