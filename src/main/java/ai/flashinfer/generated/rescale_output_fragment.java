package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/accumulator.cuh:2 (function). */
public final class rescale_output_fragment implements ai.flashinfer.NativeMappable {
    private final long address;
    public rescale_output_fragment(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/accumulator.cuh:2 */
    public static native void attention_mla_swa_sm90_device_accumulator_rescale_output_fragment();
}
