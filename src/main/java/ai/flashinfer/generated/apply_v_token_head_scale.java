package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1608 (function). */
public final class apply_v_token_head_scale implements ai.flashinfer.NativeMappable {
    private final long address;
    public apply_v_token_head_scale(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1608 */
    public static native void attention_prefill_apply_v_token_head_scale();
}
