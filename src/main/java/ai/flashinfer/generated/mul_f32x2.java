package ai.flashinfer.generated;

/** Generated from mamba/ssu_mtp_common.cuh:96 (function). */
public final class mul_f32x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mul_f32x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/ssu_mtp_common.cuh:96 */
    public static native void mamba_ssu_mtp_common_mul_f32x2();
}
