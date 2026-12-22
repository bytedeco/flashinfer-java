package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:554 (function). */
public final class k_frag_apply_llama_rope implements ai.flashinfer.NativeMappable {
    private final long address;
    public k_frag_apply_llama_rope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:554 */
    public static native void attention_prefill_k_frag_apply_llama_rope();
}
