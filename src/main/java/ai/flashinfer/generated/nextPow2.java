package ai.flashinfer.generated;

/** Generated from mamba/ssu_mtp_common.cuh:31 (function). */
public final class nextPow2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public nextPow2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/ssu_mtp_common.cuh:31 */
    public static native void mamba_ssu_mtp_common_nextPow2();
}
