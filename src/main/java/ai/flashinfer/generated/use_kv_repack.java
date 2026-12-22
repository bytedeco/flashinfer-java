package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:167 (function). */
public final class use_kv_repack implements ai.flashinfer.NativeMappable {
    private final long address;
    public use_kv_repack(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:167 */
    public static native void attention_prefill_use_kv_repack();
}
