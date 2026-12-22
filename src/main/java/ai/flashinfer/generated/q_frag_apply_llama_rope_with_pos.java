package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:592 (function). */
public final class q_frag_apply_llama_rope_with_pos implements ai.flashinfer.NativeMappable {
    private final long address;
    public q_frag_apply_llama_rope_with_pos(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:592 */
    public static native void attention_prefill_q_frag_apply_llama_rope_with_pos();
}
