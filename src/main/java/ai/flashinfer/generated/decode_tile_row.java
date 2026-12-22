package ai.flashinfer.generated;

/** Generated from megamoe/mxfp4_dequant.cuh:132 (function). */
public final class decode_tile_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public decode_tile_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/mxfp4_dequant.cuh:132 */
    public static native void megamoe_mxfp4_dequant_decode_tile_row();
}
