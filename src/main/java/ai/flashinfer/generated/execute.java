package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/qk_sequence.cuh:14 (function). */
public final class execute implements ai.flashinfer.NativeMappable {
    private final long address;
    public execute(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/qk_sequence.cuh:14 */
    public static native void attention_mla_swa_sm90_device_qk_sequence_execute();
}
