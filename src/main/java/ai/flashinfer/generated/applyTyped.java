package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:311 (function). */
public final class applyTyped implements ai.flashinfer.NativeMappable {
    private final long address;
    public applyTyped(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:311 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_applyTyped();
}
