package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:169 (function). */
public final class topkOEM implements ai.flashinfer.NativeMappable {
    private final long address;
    public topkOEM(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:169 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_topkOEM();
}
