package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:212 (function). */
public final class cvt_rs_f16x2_f32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public cvt_rs_f16x2_f32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:212 */
    public static native void mamba_conversion_cvt_rs_f16x2_f32();
    /** mamba/conversion.cuh:241 */
    public static native void mamba_conversion_cvt_rs_f16x2_f32_2();
}
