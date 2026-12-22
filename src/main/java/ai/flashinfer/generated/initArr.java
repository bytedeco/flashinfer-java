package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:258 (function). */
public final class initArr implements ai.flashinfer.NativeMappable {
    private final long address;
    public initArr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:258 */
    public static native void trtllm_fused_moe_RoutingKernel_initArr();
}
