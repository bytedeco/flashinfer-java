package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1165 (function). */
public final class compute_rope_freq implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_rope_freq(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1165 */
    public static native void attention_prefill_compute_rope_freq();
}
