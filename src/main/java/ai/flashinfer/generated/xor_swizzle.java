package ai.flashinfer.generated;

/** Generated from mamba/ssu_mtp_common.cuh:54 (function). */
public final class xor_swizzle implements ai.flashinfer.NativeMappable {
    private final long address;
    public xor_swizzle(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/ssu_mtp_common.cuh:54 */
    public static native void mamba_ssu_mtp_common_xor_swizzle();
}
