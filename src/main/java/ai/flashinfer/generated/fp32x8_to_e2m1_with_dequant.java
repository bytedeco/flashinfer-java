package ai.flashinfer.generated;

/** Generated from experimental/resserve/quant_utils.cuh:79 (function). */
public final class fp32x8_to_e2m1_with_dequant implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp32x8_to_e2m1_with_dequant(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** experimental/resserve/quant_utils.cuh:79 */
    public static native void experimental_resserve_quant_utils_fp32x8_to_e2m1_with_dequant();
}
