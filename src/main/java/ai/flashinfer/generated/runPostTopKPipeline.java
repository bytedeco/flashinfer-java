package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.h:487 (function). */
public final class runPostTopKPipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public runPostTopKPipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.h:487 */
    public static native void trtllm_fused_moe_RoutingKernel_runPostTopKPipeline();
}
