package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.h:31 (class). */
public final class PackedScoreIdx implements ai.flashinfer.NativeMappable {
    private final long address;
    public PackedScoreIdx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fused_moe/RoutingKernel.h. */
    public native long score();
    /** Mapped field from trtllm/fused_moe/RoutingKernel.h. */
    public native long idx();
}
