package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:244 (function). */
public final class variant implements ai.flashinfer.NativeMappable {
    private final long address;
    public variant(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:244 */
    public static native void attention_persistent_variant();
    /** attention/prefill.cuh:2706 */
    public static native void attention_prefill_variant();
    /** attention/prefill.cuh:3446 */
    public static native void attention_prefill_variant_2();
    /** attention/prefill.cuh:4372 */
    public static native void attention_prefill_variant_3();
    /** attention/decode.cuh:246 */
    public static native void attention_decode_variant();
    /** attention/decode.cuh:444 */
    public static native void attention_decode_variant_2();
    /** attention/decode.cuh:987 */
    public static native void attention_decode_variant_3();
    /** attention/hopper/prefill_sm90.cuh:235 */
    public static native void attention_hopper_prefill_sm90_variant();
    /** attention/hopper/quantization/prefill_sm90.cuh:211 */
    public static native void attention_hopper_quantization_prefill_sm90_variant();
}
