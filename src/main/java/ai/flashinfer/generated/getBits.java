package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:240 (function). */
public final class getBits implements ai.flashinfer.NativeMappable {
    private final long address;
    public getBits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:240 */
    public static native void trtllm_fused_moe_RoutingKernel_getBits();
}
