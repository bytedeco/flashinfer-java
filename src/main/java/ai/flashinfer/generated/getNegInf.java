package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:498 (function). */
public final class getNegInf implements ai.flashinfer.NativeMappable {
    private final long address;
    public getNegInf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:498 */
    public static native void attention_prefill_getNegInf();
}
