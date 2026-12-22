package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/qk.cuh:13 (function). */
public final class execute_qk_program implements ai.flashinfer.NativeMappable {
    private final long address;
    public execute_qk_program(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/qk.cuh:13 */
    public static native void attention_mla_swa_sm90_device_qk_execute_qk_program();
}
