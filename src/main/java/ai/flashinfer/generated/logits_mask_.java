package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:550 (function). */
public final class logits_mask_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public logits_mask_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:550 */
    public static native void attention_mla_hopper_logits_mask_();
    /** attention/mla.cuh:443 */
    public static native void attention_mla_logits_mask_();
}
