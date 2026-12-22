package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:144 (function). */
public final class topkCompareSwap implements ai.flashinfer.NativeMappable {
    private final long address;
    public topkCompareSwap(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:144 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_topkCompareSwap();
}
