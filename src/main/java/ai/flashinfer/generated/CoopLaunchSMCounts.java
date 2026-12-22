package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:61 (class). */
public final class CoopLaunchSMCounts implements ai.flashinfer.NativeMappable {
    private final long address;
    public CoopLaunchSMCounts(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fused_moe/RoutingKernel.cuh. */
    public native long moeSms();
    /** Mapped field from trtllm/fused_moe/RoutingKernel.cuh. */
    public native long reservedSms();
}
