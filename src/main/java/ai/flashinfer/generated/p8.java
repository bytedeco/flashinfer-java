package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:3968 (function). */
public final class p8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public p8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:3968 */
    public static native void attention_prefill_p8();
    /** attention/prefill.cuh:4177 */
    public static native void attention_prefill_p8_2();
}
