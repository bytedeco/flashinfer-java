package ai.flashinfer.generated;

/** Generated from megamoe/sm120_mxfp4_mega_moe.cuh:501 (class). */
public final class XRing implements ai.flashinfer.NativeMappable {
    private final long address;
    public XRing(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/sm120_mxfp4_mega_moe.cuh. */
    public native long seq();
}
