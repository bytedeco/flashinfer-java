package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:457 (function). */
public final class IsInvalid implements ai.flashinfer.NativeMappable {
    private final long address;
    public IsInvalid(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:457 */
    public static native void attention_prefill_IsInvalid();
}
