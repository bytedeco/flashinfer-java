package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:116 (function). */
public final class logCoopLaunchSMCounts implements ai.flashinfer.NativeMappable {
    private final long address;
    public logCoopLaunchSMCounts(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:116 */
    public static native void trtllm_fused_moe_RoutingKernel_logCoopLaunchSMCounts();
}
