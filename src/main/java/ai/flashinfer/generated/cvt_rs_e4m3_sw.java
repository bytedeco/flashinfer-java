package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:380 (function). */
public final class cvt_rs_e4m3_sw implements ai.flashinfer.NativeMappable {
    private final long address;
    public cvt_rs_e4m3_sw(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:380 */
    public static native void mamba_conversion_cvt_rs_e4m3_sw();
}
