package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1805 (function). */
public final class compute_qk_fp4_rope implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_qk_fp4_rope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1805 */
    public static native void attention_prefill_compute_qk_fp4_rope();
}
