package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1587 (function). */
public final class apply_scale_packed2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public apply_scale_packed2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1587 */
    public static native void attention_prefill_apply_scale_packed2();
}
