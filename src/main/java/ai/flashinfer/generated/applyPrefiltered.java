package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:802 (function). */
public final class applyPrefiltered implements ai.flashinfer.NativeMappable {
    private final long address;
    public applyPrefiltered(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:802 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_applyPrefiltered();
}
