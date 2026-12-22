package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/qk.cuh:126 (function). */
public final class run_qk_role implements ai.flashinfer.NativeMappable {
    private final long address;
    public run_qk_role(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/qk.cuh:126 */
    public static native void attention_mla_swa_sm90_device_qk_run_qk_role();
}
