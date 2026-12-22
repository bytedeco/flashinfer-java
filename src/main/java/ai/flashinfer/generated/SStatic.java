package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:88 (class). */
public final class SStatic implements ai.flashinfer.NativeMappable {
    private final long address;
    public SStatic(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from fused_moe/bf16_moe_decode_sm103.cuh. */
    public native long tbl_ready();
    /** Mapped field from fused_moe/bf16_moe_decode_sm103.cuh. */
    public native long tlslot();
    /** Mapped field from fused_moe/bf16_moe_decode_sm103.cuh. */
    public native long n_first();
}
