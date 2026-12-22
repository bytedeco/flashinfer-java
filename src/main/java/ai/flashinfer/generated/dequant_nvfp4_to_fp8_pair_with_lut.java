package ai.flashinfer.generated;

/** Generated from megamoe/nvfp4_dequant.cuh:89 (function). */
public final class dequant_nvfp4_to_fp8_pair_with_lut implements ai.flashinfer.NativeMappable {
    private final long address;
    public dequant_nvfp4_to_fp8_pair_with_lut(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/nvfp4_dequant.cuh:89 */
    public static native void megamoe_nvfp4_dequant_dequant_nvfp4_to_fp8_pair_with_lut();
}
