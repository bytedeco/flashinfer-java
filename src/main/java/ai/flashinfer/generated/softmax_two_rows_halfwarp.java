package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/softmax.cuh:89 (function). */
public final class softmax_two_rows_halfwarp implements ai.flashinfer.NativeMappable {
    private final long address;
    public softmax_two_rows_halfwarp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/softmax.cuh:89 */
    public static native void attention_mla_swa_sm90_device_softmax_softmax_two_rows_halfwarp();
}
