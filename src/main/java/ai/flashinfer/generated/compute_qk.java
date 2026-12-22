package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1629 (function). */
public final class compute_qk implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_qk(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1629 */
    public static native void attention_prefill_compute_qk();
    /** attention/decode.cuh:62 */
    public static native void attention_decode_compute_qk();
}
