package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:425 (function). */
public final class cvt_rs_e4m3x4_f32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public cvt_rs_e4m3x4_f32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:425 */
    public static native void mamba_conversion_cvt_rs_e4m3x4_f32();
}
