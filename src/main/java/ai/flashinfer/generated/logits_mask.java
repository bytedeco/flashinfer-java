package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1972 (function). */
public final class logits_mask implements ai.flashinfer.NativeMappable {
    private final long address;
    public logits_mask(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1972 */
    public static native void attention_prefill_logits_mask();
}
