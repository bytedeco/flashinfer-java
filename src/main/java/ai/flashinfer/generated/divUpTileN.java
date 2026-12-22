package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:182 (function). */
public final class divUpTileN implements ai.flashinfer.NativeMappable {
    private final long address;
    public divUpTileN(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:182 */
    public static native void trtllm_fused_moe_RoutingKernel_divUpTileN();
    /** trtllm/fused_moe/RoutingKernel.cuh:190 */
    public static native void trtllm_fused_moe_RoutingKernel_divUpTileN_2();
}
