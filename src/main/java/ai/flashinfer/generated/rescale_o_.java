package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:574 (function). */
public final class rescale_o_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public rescale_o_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:574 */
    public static native void attention_mla_hopper_rescale_o_();
}
