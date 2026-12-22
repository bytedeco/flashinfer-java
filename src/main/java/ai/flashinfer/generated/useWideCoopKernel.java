package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:106 (function). */
public final class useWideCoopKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public useWideCoopKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:106 */
    public static native void trtllm_fused_moe_RoutingKernel_useWideCoopKernel();
}
