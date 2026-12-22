package ai.flashinfer.generated;

/** Generated from mamba/ssu_mtp_common.cuh:167 (function). */
public final class computeBlockScaleEncode implements ai.flashinfer.NativeMappable {
    private final long address;
    public computeBlockScaleEncode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/ssu_mtp_common.cuh:167 */
    public static native void mamba_ssu_mtp_common_computeBlockScaleEncode();
}
