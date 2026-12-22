package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:689 (function). */
public final class page_produce_kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public page_produce_kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:689 */
    public static native void attention_prefill_page_produce_kv();
}
