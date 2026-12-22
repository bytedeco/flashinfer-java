package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:1356 (function). */
public final class routingIndicesCoopKernelWide implements ai.flashinfer.NativeMappable {
    private final long address;
    public routingIndicesCoopKernelWide(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:1356 */
    public static native void trtllm_fused_moe_RoutingKernel_routingIndicesCoopKernelWide();
}
