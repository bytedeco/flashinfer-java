package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:572 (function). */
public final class q_frag_apply_llama_rope implements ai.flashinfer.NativeMappable {
    private final long address;
    public q_frag_apply_llama_rope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:572 */
    public static native void attention_prefill_q_frag_apply_llama_rope();
}
