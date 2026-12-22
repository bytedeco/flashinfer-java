package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:1089 (function). */
public final class routingIndicesCoopKernelImpl implements ai.flashinfer.NativeMappable {
    private final long address;
    public routingIndicesCoopKernelImpl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:1089 */
    public static native void trtllm_fused_moe_RoutingKernel_routingIndicesCoopKernelImpl();
}
