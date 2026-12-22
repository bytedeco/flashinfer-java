package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1904 (function). */
public final class logits_transform implements ai.flashinfer.NativeMappable {
    private final long address;
    public logits_transform(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1904 */
    public static native void attention_prefill_logits_transform();
}
