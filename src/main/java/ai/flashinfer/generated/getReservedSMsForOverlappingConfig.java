package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:71 (function). */
public final class getReservedSMsForOverlappingConfig implements ai.flashinfer.NativeMappable {
    private final long address;
    public getReservedSMsForOverlappingConfig(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:71 */
    public static native void trtllm_fused_moe_RoutingKernel_getReservedSMsForOverlappingConfig();
}
