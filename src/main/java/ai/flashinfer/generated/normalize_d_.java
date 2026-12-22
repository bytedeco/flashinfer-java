package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:640 (function). */
public final class normalize_d_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public normalize_d_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:640 */
    public static native void attention_mla_hopper_normalize_d_();
    /** attention/mla.cuh:718 */
    public static native void attention_mla_normalize_d_();
}
