package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_activation.h:15 (class). */
public final class ReluClampParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public ReluClampParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from colonels/fused_moe_activation.h. */
    public native long clamp();
}
