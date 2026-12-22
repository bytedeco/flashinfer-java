package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:1352 (function). */
public final class routingIndicesCoopKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public routingIndicesCoopKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:1352 */
    public static native void trtllm_fused_moe_RoutingKernel_routingIndicesCoopKernel();
}
