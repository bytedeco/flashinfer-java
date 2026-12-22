package ai.flashinfer.generated;

/** Generated from megamoe/mxfp4_dequant.cuh:74 (function). */
public final class make_scaled_lut implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_scaled_lut(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/mxfp4_dequant.cuh:74 */
    public static native void megamoe_mxfp4_dequant_make_scaled_lut();
}
