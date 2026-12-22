package ai.flashinfer.generated;

/** Generated from megamoe/mxfp4_dequant.cuh:144 (function). */
public final class init_scaled_lut implements ai.flashinfer.NativeMappable {
    private final long address;
    public init_scaled_lut(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/mxfp4_dequant.cuh:144 */
    public static native void megamoe_mxfp4_dequant_init_scaled_lut();
}
