package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2016 (function). */
public final class logits_mask_multi_item_scoring implements ai.flashinfer.NativeMappable {
    private final long address;
    public logits_mask_multi_item_scoring(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2016 */
    public static native void attention_prefill_logits_mask_multi_item_scoring();
}
