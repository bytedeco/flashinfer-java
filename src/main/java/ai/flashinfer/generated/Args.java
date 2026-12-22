package ai.flashinfer.generated;

/** Generated from megamoe/sm120_mxfp4_mega_moe.cuh:235 (class). */
public final class Args implements ai.flashinfer.NativeMappable {
    private final long address;
    public Args(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/sm120_mxfp4_mega_moe.cuh. */
    public native long inter_scale();
    /** Mapped field from megamoe/sm120_mxfp4_mega_moe.cuh. */
    public native long peers();
    /** Mapped field from megamoe/sm120_mxfp4_mega_moe.cuh. */
    public native long gin();
    /** Mapped field from megamoe/sm120_mxfp4_mega_moe.cuh. */
    public native long chunk_rows();
    /** Mapped field from megamoe/sm120_mxfp4_mega_moe.cuh. */
    public native long swiglu_limit();
}
