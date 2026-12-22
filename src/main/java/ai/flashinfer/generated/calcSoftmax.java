package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:268 (function). */
public final class calcSoftmax implements ai.flashinfer.NativeMappable {
    private final long address;
    public calcSoftmax(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:268 */
    public static native void trtllm_fused_moe_RoutingKernel_calcSoftmax();
    /** trtllm/fused_moe/RoutingKernel.cuh:301 */
    public static native void trtllm_fused_moe_RoutingKernel_calcSoftmax_2();
}
