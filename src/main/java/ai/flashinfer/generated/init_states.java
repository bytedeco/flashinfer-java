package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1214 (function). */
public final class init_states implements ai.flashinfer.NativeMappable {
    private final long address;
    public init_states(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1214 */
    public static native void attention_prefill_init_states();
}
