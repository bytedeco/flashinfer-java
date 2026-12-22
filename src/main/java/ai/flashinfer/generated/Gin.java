package ai.flashinfer.generated;

/** Generated from megamoe/sm120_mxfp4_mega_moe.cuh:220 (class). */
public final class Gin implements ai.flashinfer.NativeMappable {
    private final long address;
    public Gin(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/sm120_mxfp4_mega_moe.cuh. */
    public native long mask();
    /** Mapped field from megamoe/sm120_mxfp4_mega_moe.cuh. */
    public native long nctx();
}
