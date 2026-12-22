package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:55 (class). */
public final class ReservedSMsForOverlappingConfig implements ai.flashinfer.NativeMappable {
    private final long address;
    public ReservedSMsForOverlappingConfig(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fused_moe/RoutingKernel.cuh. */
    public native long reservedSms();
    /** Mapped field from trtllm/fused_moe/RoutingKernel.cuh. */
    public native long isSet();
}
