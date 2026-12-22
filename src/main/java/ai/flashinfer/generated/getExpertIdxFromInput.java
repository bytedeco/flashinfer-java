package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:1370 (function). */
public final class getExpertIdxFromInput implements ai.flashinfer.NativeMappable {
    private final long address;
    public getExpertIdxFromInput(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:1370 */
    public static native void trtllm_fused_moe_RoutingKernel_getExpertIdxFromInput();
}
