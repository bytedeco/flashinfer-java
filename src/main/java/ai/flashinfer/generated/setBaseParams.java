package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.h:191 (function). */
public final class setBaseParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public setBaseParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.h:191 */
    public static native void trtllm_fused_moe_RoutingKernel_setBaseParams();
}
