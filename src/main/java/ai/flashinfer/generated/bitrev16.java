package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:283 (function). */
public final class bitrev16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public bitrev16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:283 */
    public static native void mamba_conversion_bitrev16();
}
