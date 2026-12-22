package ai.flashinfer.generated;

/** Generated from megamoe/mxfp4_dequant.cuh:158 (function). */
public final class dequant_word implements ai.flashinfer.NativeMappable {
    private final long address;
    public dequant_word(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/mxfp4_dequant.cuh:158 */
    public static native void megamoe_mxfp4_dequant_dequant_word();
}
