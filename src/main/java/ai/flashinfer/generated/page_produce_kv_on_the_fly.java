package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:782 (function). */
public final class page_produce_kv_on_the_fly implements ai.flashinfer.NativeMappable {
    private final long address;
    public page_produce_kv_on_the_fly(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:782 */
    public static native void attention_prefill_page_produce_kv_on_the_fly();
}
