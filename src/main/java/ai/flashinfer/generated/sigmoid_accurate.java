package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:562 (function). */
public final class sigmoid_accurate implements ai.flashinfer.NativeMappable {
    private final long address;
    public sigmoid_accurate(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:562 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_sigmoid_accurate();
    /** trtllm/fused_moe/RoutingKernel.cuh:146 */
    public static native void trtllm_fused_moe_RoutingKernel_sigmoid_accurate();
}
