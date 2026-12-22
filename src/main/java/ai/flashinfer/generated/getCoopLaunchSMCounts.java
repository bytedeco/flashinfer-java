package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:89 (function). */
public final class getCoopLaunchSMCounts implements ai.flashinfer.NativeMappable {
    private final long address;
    public getCoopLaunchSMCounts(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:89 */
    public static native void trtllm_fused_moe_RoutingKernel_getCoopLaunchSMCounts();
}
