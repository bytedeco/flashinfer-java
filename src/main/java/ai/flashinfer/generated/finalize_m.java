package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2309 (function). */
public final class finalize_m implements ai.flashinfer.NativeMappable {
    private final long address;
    public finalize_m(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2309 */
    public static native void attention_prefill_finalize_m();
}
