package ai.flashinfer.generated;

/** Generated from mamba/ssu_mtp_common.cuh:44 (function). */
public final class get_warp_role implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_warp_role(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/ssu_mtp_common.cuh:44 */
    public static native void mamba_ssu_mtp_common_get_warp_role();
}
