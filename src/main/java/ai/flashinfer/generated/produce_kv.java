package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:627 (function). */
public final class produce_kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public produce_kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:627 */
    public static native void attention_prefill_produce_kv();
}
