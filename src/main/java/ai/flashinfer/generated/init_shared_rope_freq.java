package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1195 (function). */
public final class init_shared_rope_freq implements ai.flashinfer.NativeMappable {
    private final long address;
    public init_shared_rope_freq(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1195 */
    public static native void attention_prefill_init_shared_rope_freq();
}
