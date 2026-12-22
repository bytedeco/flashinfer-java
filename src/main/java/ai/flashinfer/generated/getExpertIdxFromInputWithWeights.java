package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:1381 (function). */
public final class getExpertIdxFromInputWithWeights implements ai.flashinfer.NativeMappable {
    private final long address;
    public getExpertIdxFromInputWithWeights(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:1381 */
    public static native void trtllm_fused_moe_RoutingKernel_getExpertIdxFromInputWithWeights();
}
