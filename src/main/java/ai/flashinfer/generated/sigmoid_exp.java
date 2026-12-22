package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:560 (function). */
public final class sigmoid_exp implements ai.flashinfer.NativeMappable {
    private final long address;
    public sigmoid_exp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:560 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_sigmoid_exp();
    /** trtllm/fused_moe/RoutingKernel.cuh:152 */
    public static native void trtllm_fused_moe_RoutingKernel_sigmoid_exp();
}
