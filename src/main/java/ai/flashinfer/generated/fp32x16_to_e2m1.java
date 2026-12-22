package ai.flashinfer.generated;

/** Generated from experimental/resserve/quant_utils.cuh:172 (function). */
public final class fp32x16_to_e2m1 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp32x16_to_e2m1(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** experimental/resserve/quant_utils.cuh:172 */
    public static native void experimental_resserve_quant_utils_fp32x16_to_e2m1();
}
