package ai.flashinfer.generated;

/** Generated from megamoe/mxfp4_dequant.cuh:150 (function). */
public final class load_scaled_lut implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_scaled_lut(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/mxfp4_dequant.cuh:150 */
    public static native void megamoe_mxfp4_dequant_load_scaled_lut();
}
