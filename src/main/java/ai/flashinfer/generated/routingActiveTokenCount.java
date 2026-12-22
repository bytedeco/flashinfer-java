package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.h:233 (function). */
public final class routingActiveTokenCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public routingActiveTokenCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.h:233 */
    public static native void trtllm_fused_moe_RoutingKernel_routingActiveTokenCount();
}
