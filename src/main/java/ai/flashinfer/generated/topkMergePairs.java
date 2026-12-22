package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:158 (function). */
public final class topkMergePairs implements ai.flashinfer.NativeMappable {
    private final long address;
    public topkMergePairs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:158 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_topkMergePairs();
}
