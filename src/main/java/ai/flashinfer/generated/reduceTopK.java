package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:270 (function). */
public final class reduceTopK implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduceTopK(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:270 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_reduceTopK();
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:289 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_reduceTopK_2();
}
