package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/wgmma.cuh:2 (function). */
public final class issue_wgmma implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_wgmma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/wgmma.cuh:2 */
    public static native void attention_mla_swa_sm90_device_wgmma_issue_wgmma();
}
