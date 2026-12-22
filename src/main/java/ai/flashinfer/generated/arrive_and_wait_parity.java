package ai.flashinfer.generated;

/** Generated from mamba/ssu_mtp_common.cuh:70 (function). */
public final class arrive_and_wait_parity implements ai.flashinfer.NativeMappable {
    private final long address;
    public arrive_and_wait_parity(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/ssu_mtp_common.cuh:70 */
    public static native void mamba_ssu_mtp_common_arrive_and_wait_parity();
}
