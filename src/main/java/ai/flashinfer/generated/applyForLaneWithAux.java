package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:616 (function). */
public final class applyForLaneWithAux implements ai.flashinfer.NativeMappable {
    private final long address;
    public applyForLaneWithAux(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:616 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_applyForLaneWithAux();
}
