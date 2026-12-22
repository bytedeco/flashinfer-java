package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1770 (function). */
public final class load_fp4_k_frag_scaled implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_fp4_k_frag_scaled(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1770 */
    public static native void attention_prefill_load_fp4_k_frag_scaled();
}
